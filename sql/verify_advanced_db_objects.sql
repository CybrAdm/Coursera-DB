-- ============================================================================
-- Verification / Execution Queries for pgAdmin Screenshots
-- ============================================================================

-- 1. Query the View
SELECT * FROM v_course_catalog_details ORDER BY course_id;

-- 2. Refresh & Query the Materialized View
REFRESH MATERIALIZED VIEW mv_course_performance_summary;
SELECT * FROM mv_course_performance_summary ORDER BY course_id;

-- 3. Execute the PL/pgSQL Function
SELECT
    course_id,
    title,
    price AS original_price,
    fn_calculate_discounted_price(course_id, 'WELCOME20') AS price_with_welcome20,
    fn_calculate_discounted_price(course_id, 'STUDENT50') AS price_with_student50
FROM course
ORDER BY course_id;

-- 4. Execute the Stored Procedure and inspect updated enrollment
CALL sp_update_enrollment_progress(3, 2, 75.00, NULL);
SELECT learner_id, course_id, progress, status, grade
FROM enrollment
WHERE learner_id = 3 AND course_id = 2;

-- 5. Inspect Index definition and lookup query
SELECT indexname, indexdef
FROM pg_indexes
WHERE tablename = 'enrollment' AND indexname = 'idx_enrollment_course_status';

SELECT learner_id, course_id, enroll_date, progress, status
FROM enrollment
WHERE course_id = 2 AND status = 'Active';
