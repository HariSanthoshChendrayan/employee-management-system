# Employee Management System (EMS)

## Technologies
- Java 21 & Spring Boot 3.4.2
- Spring Security with BCrypt hashing
- Spring Data JPA with MySQL (auto-creates `ems_db`)
- Thymeleaf, HTML5, CSS3, JavaScript

## Configured Roles & Dashboards
1. **Admin** (`/admin/dashboard`): System overview, active user toggle, user deletion, account updates.
2. **HR** (`/hr/dashboard`): Staff directory, department distribution, onboarding, compensation view.
3. **Manager** (`/manager/dashboard`): Department team overview, task assignments, 1-5 star reviews.
4. **Employee** (`/employee/dashboard`): Personal profile, contact number edits, leave request submissions.

## Demo Accounts
- **Admin**: `admin` / `admin123`
- **HR**: `hr_sarah` / `hr123`
- **Manager**: `mgr_john` / `mgr123`
- **Employee**: `emp_emma` / `emp123`

## Running the Application
```powershell
# Set your MySQL password (if different from root) and start:
$env:DB_USERNAME="root"
$env:DB_PASSWORD="your_mysql_password"

# Launch Spring Boot
& 'C:\Users\Santhosh\.m2\wrapper\dists\apache-maven-3.10.1\0533dd77e4cdfed563aa13aebe806065f2920a12f2ab9be1d5ecae2042eae982\bin\mvn.cmd' spring-boot:run
```

Open your browser at `http://localhost:8080/signin`.
