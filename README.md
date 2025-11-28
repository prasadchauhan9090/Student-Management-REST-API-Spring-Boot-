🎓 Student Management REST API (Spring Boot)
A simple and powerful Spring Boot REST API to perform CRUD operations (Create, Read, Update, Delete) on student records. Perfect for beginners and backend practice projects.

✨ Features

✅ Create student records
✅ Fetch all or single student details
✅ Update existing student data
✅ Delete student records by ID
✅ JSON-based request/response

🛠️ Tech Stack

Language: Java

Framework: Spring Boot

Architecture: REST API

Data Format: JSON


API Endpoints
Operation	HTTP Method	Endpoint
📥 Get All Students	GET	http://localhost:8080/students
🔍 Get Student by Roll No	GET	http://localhost:8080/student/{rollNo}
➕ Add Student	POST	http://localhost:8080/student/add
✏️ Update Student	PUT	http://localhost:8080/student/update/{id}
❌ Delete Student	DELETE	http://localhost:8080/student/delete/{id}



[
  { "name": "CHAUHAN", "percentage": 99.0, "branch": "CSE", "rollNo": 1 },
  { "name": "PK PK", "percentage": 100.0, "branch": "EEE", "rollNo": 2 },
  { "name": "SHANVI K CHAUHAN", "percentage": 98.0, "branch": "IT", "rollNo": 4 },
  { "name": "SHANVI K CHAUHAN", "percentage": 98.0, "branch": "IT", "rollNo": 5 },
  { "name": "KING", "percentage": 88.0, "branch": "MPC", "rollNo": 6 },
  { "name": "KORRA K CHAUHAN", "percentage": 97.0, "branch": "BIPC", "rollNo": 7 },
  { "name": "QUEEN", "percentage": 74.0, "branch": "MEC", "rollNo": 8 },
  { "name": "chauhan korra", "percentage": 88.0, "branch": "MPC", "rollNo": 9 },
  { "name": "mooni K CHAUHAN", "percentage": 97.0, "branch": "BIPC", "rollNo": 10 }
]



🧾 Example Request – Add Student
{
  "name": "JOHN DOE",
  "percentage": 85.5,
  "branch": "CSE",
  "rollNo": 11
}

🧪 Testing Tools

You can test the APIs using:

✅ Postman

✅ cURL

✅ Browser (for GET methods)


