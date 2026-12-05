CAREPOINT - HOSPITAL MANAGEMENT SYSTEM (REDESIGNED JAVA DESKTOP UI)

This is a separate redesigned copy. It does not modify your original web project or your earlier Java project.
It uses the existing MySQL database named hospital_db. It does not create, drop, truncate, or reset tables.

REQUIREMENTS
- JDK 17 or newer
- Maven 3.9 or newer
- MySQL Server running, with hospital_db already imported

OPEN IN VS CODE
1. Extract this ZIP to a new folder, for example Downloads\HospitalManagementAAT_Redesigned.
2. In VS Code choose File > Open Folder and open the extracted folder.
3. Open Terminal > New Terminal.
4. Set your MySQL credentials in that terminal (replace the password locally; do not share it):
   $env:HMS_DB_USER = "root"
   $env:HMS_DB_PASSWORD = "YOUR_MYSQL_PASSWORD"
5. Build the app:
   mvn clean package
6. Run it:
   java -jar .\target\hospital-management-aat-redesigned-1.0.0.jar

DATABASE SETTINGS
Default database URL: jdbc:mysql://localhost:3306/hospital_db?serverTimezone=UTC
Optional environment variables:
HMS_DB_URL, HMS_DB_USER, HMS_DB_PASSWORD

FEATURES
- Modern website-style Java Swing interface with navigation sidebar and dashboard cards
- Patient, doctor, appointment and bill record management
- Add, edit and delete operations (uses table primary keys)
- Search/filter records
- Database summary and CSV export

SAFETY
- No DROP DATABASE, DROP TABLE, TRUNCATE or automatic reset statements are included.
- Use this as a separate folder; keep your existing working project unchanged.
