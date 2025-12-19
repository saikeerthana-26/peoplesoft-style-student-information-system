# PeopleSoft-Style Student Information System (SIS)

This project simulates core PeopleSoft Campus Solutions workflows using a simplified Student Information System.

## What This Project Does
- Manages students, courses, enrollments, and grades using a normalized relational schema
- Uses Spring Boot as a thin application layer without auto-DDL
- Implements SQL-driven batch jobs similar to PeopleSoft SQR processes
- Focuses on data integrity, reporting, and enterprise-safe change practices

## Tech Stack
- Java 17
- Spring Boot 3
- PostgreSQL
- Maven

## Why This Project
The goal is to demonstrate understanding of enterprise and legacy-friendly system design commonly found in higher education environments, rather than modern UI-focused development.

## Key Features
- Manually created database schema (no auto-generation)
- Health check endpoint to validate DB connectivity
- Batch jobs for reporting and auditing (SQR-style)
