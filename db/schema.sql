CREATE TABLE users (
  user_id SERIAL PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) UNIQUE NOT NULL,
  role VARCHAR(20) CHECK (role IN ('ADMIN','FACULTY','STUDENT'))
);

CREATE TABLE courses (
  course_id SERIAL PRIMARY KEY,
  course_code VARCHAR(20) NOT NULL,
  course_name VARCHAR(100) NOT NULL,
  faculty_id INT REFERENCES users(user_id)
);

CREATE TABLE enrollments (
  enrollment_id SERIAL PRIMARY KEY,
  student_id INT REFERENCES users(user_id),
  course_id INT REFERENCES courses(course_id),
  enrolled_on DATE DEFAULT CURRENT_DATE
);

CREATE TABLE grades (
  grade_id SERIAL PRIMARY KEY,
  enrollment_id INT REFERENCES enrollments(enrollment_id),
  grade VARCHAR(2),
  updated_on TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
