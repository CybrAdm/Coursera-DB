-- ============================================================================
-- Coursera DBMS Project - Phase 2: Advanced Database Objects & Optimization
-- PostgreSQL SQL Script (View, Materialized View, Function, Procedure, Index)
-- ============================================================================

-- 1. VIEW: Simplifies complex joins across courses, universities, categories, and instructors
CREATE OR REPLACE VIEW v_course_catalog_details AS
SELECT
    c.course_id,
    c.title AS course_title,
    c.level,
    c.price,
    c.language,
    u.name AS university_name,
    u.country AS university_country,
    cat.name AS category_name,
    parent_cat.name AS parent_category_name,
    usr.fname || ' ' || usr.lname AS instructor_name,
    ci.role AS instructor_role,
    i.rating AS instructor_rating
FROM course c
JOIN university u ON u.university_id = c.university_id
LEFT JOIN category cat ON cat.category_id = c.category_id
LEFT JOIN category parent_cat ON parent_cat.category_id = cat.parent_category_id
LEFT JOIN course_instructor ci ON ci.course_id = c.course_id
LEFT JOIN instructor i ON i.user_id = ci.instructor_id
LEFT JOIN "user" usr ON usr.user_id = i.user_id;

-- 2. MATERIALIZED VIEW: Aggregates reporting metrics (enrollments, reviews, revenue) per course
DROP MATERIALIZED VIEW IF EXISTS mv_course_performance_summary;
CREATE MATERIALIZED VIEW mv_course_performance_summary AS
SELECT
    c.course_id,
    c.title AS course_title,
    c.level,
    c.price,
    e_stats.total_enrollments,
    ROUND(e_stats.avg_progress, 2) AS avg_progress,
    r_stats.total_reviews,
    ROUND(r_stats.avg_rating, 2) AS avg_rating,
    p_stats.total_revenue
FROM course c
LEFT JOIN (
    SELECT
        course_id,
        COUNT(*) AS total_enrollments,
        AVG(progress) AS avg_progress
    FROM enrollment
    GROUP BY course_id
) e_stats ON e_stats.course_id = c.course_id
LEFT JOIN (
    SELECT
        course_id,
        COUNT(*) AS total_reviews,
        AVG(rating) AS avg_rating
    FROM review
    GROUP BY course_id
) r_stats ON r_stats.course_id = c.course_id
LEFT JOIN (
    SELECT
        course_id,
        SUM(amount) AS total_revenue
    FROM payment
    WHERE status = 'Completed'
    GROUP BY course_id
) p_stats ON p_stats.course_id = c.course_id;

-- 3. PL/pgSQL FUNCTION: Calculates the final course price after applying a valid coupon code
CREATE OR REPLACE FUNCTION fn_calculate_discounted_price(
    p_course_id INT,
    p_coupon_code VARCHAR DEFAULT NULL
)
RETURNS DECIMAL(8, 2)
LANGUAGE plpgsql
AS $$
DECLARE
    v_base_price DECIMAL(8, 2);
    v_discount DECIMAL(5, 2) := 0;
BEGIN
    SELECT price INTO v_base_price
    FROM course
    WHERE course_id = p_course_id;

    IF v_base_price IS NULL THEN
        RAISE EXCEPTION 'Course with ID % does not exist.', p_course_id;
    END IF;

    IF p_coupon_code IS NOT NULL THEN
        SELECT discount_percent INTO v_discount
        FROM coupon
        WHERE code = p_coupon_code
          AND expiry_date >= CURRENT_DATE;

        IF v_discount IS NULL THEN
            v_discount := 0;
        END IF;
    END IF;

    RETURN ROUND(v_base_price * (1 - v_discount / 100.0), 2);
END;
$$;

-- 4. PL/pgSQL STORED PROCEDURE: Updates a learner's enrollment progress and completion status
CREATE OR REPLACE PROCEDURE sp_update_enrollment_progress(
    p_learner_id INT,
    p_course_id INT,
    p_new_progress DECIMAL(5, 2),
    p_grade DECIMAL(5, 2) DEFAULT NULL
)
LANGUAGE plpgsql
AS $$
DECLARE
    v_new_status VARCHAR(50);
BEGIN
    IF p_new_progress < 0 OR p_new_progress > 100 THEN
        RAISE EXCEPTION 'Progress must be between 0 and 100. Got: %', p_new_progress;
    END IF;

    IF p_new_progress = 100 THEN
        v_new_status := 'Completed';
    ELSE
        v_new_status := 'Active';
    END IF;

    UPDATE enrollment
    SET progress = p_new_progress,
        status = v_new_status
    WHERE learner_id = p_learner_id
      AND course_id = p_course_id;

    IF NOT FOUND THEN
        RAISE EXCEPTION 'Enrollment not found for learner_id=% and course_id=%', p_learner_id, p_course_id;
    END IF;

    IF p_grade IS NOT NULL THEN
        UPDATE enrollment
        SET grade = p_grade
        WHERE learner_id = p_learner_id
          AND course_id = p_course_id;
    END IF;
END;
$$;

-- 5. INDEXING STRATEGY: Composite index to optimize enrollment lookup queries by course and status
CREATE INDEX IF NOT EXISTS idx_enrollment_course_status
ON enrollment (course_id, status);
