const BASE_URL = "http://localhost:8080/api";

// Add Course
function addCourse() {
  const course = {
    courseName: document.getElementById("courseName").value,
    courseCode: document.getElementById("courseCode").value,
    courseDuration: document.getElementById("courseDuration").value,
  };

  if (!course.courseName || !course.courseCode || !course.courseDuration) {
    alert("Please fill all fields");
    return;
  }

  fetch("http://localhost:8080/api/courses", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify(course),
  })
    .then((response) => {
      if (!response.ok) {
        throw new Error("Course already exists");
      }
      return response.json();
    })
    .then((data) => {
      alert("Course added successfully");
    })
    .catch((error) => {
      alert(error.message);
    });
}

// Load Courses
function loadCourses() {
  fetch(`${BASE_URL}/courses`)
    .then((res) => res.json())
    .then((data) => {
      const select = document.getElementById("courseSelect");
      data.forEach((course) => {
        const option = document.createElement("option");
        option.value = course.courseId;
        option.text = course.courseName;
        select.appendChild(option);
      });
    });
}

// Add students
function addStudent() {
  const nameInput = document.getElementById("name");
  const emailInput = document.getElementById("email");
  const courseSelect = document.getElementById("courseSelect");

  const name = nameInput.value.trim();
  const email = emailInput.value.trim();
  const courseId = courseSelect.value;

  if (!name || !email || !courseId) {
    alert("Please fill all fields");
    return;
  }

  fetch(`http://localhost:8080/api/students?courseId=${courseId}`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({
      studentName: name, // ✅ FIXED
      email: email,
    }),
  })
    .then((response) => {
      if (!response.ok) {
        throw new Error("Failed to add student");
      }
      return response.json();
    })
    .then(() => {
      alert("Student added successfully");
      nameInput.value = "";
      emailInput.value = "";
      courseSelect.value = "";
    })
    .catch((err) => {
      alert(err.message);
    });
}

//Load Students
function loadStudents() {
  fetch(`${BASE_URL}/students`)
    .then((res) => res.json())
    .then((data) => {
      const table = document.getElementById("studentsTable");
      table.innerHTML = "";

      data.forEach((s) => {
        const row = `
                    <tr>
                        <td>${s.studentName}</td>
                        <td>${s.email}</td>
                        <td>${s.course.courseName}</td>
                        <td>${s.course.courseCode}</td>
                    </tr>`;
        table.innerHTML += row;
      });
    });
}
