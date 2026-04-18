import { useState } from "react";
import { useNavigate } from "react-router-dom";
import "./Login.css";

function Login({role , setRole,setCompany}) {

  const [name, setName] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();

  const handleLogin = async () => {
    console.log("clicked")
    try {
      const resp = await fetch("http://localhost:8080/api/users/login", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify({
          username: name,
          password: password,
        }),
      });

      const data = await resp.json();
      // alert(data.status);
      let role = data.status

      setRole(role)
      if(role == "CLIENT"){
        setCompany(name);
      }
      if (role === "ADMIN") {
      navigate("/admin");
    } else if (role === "STAFF") {
      navigate("/staff");
    } else if (role === "CLIENT") {
      navigate("/client");
    } else {
      alert("Invalid Credentials");
    }

    } catch (err) {
      console.error(err);
      alert("Error connecting to server");
    }
  };

  return (
    <div className="login-container">
      <div className="login-box">
        <h2>Login</h2>

        <input
          type="text"
          placeholder="Username"
          value={name}
          onChange={(e) => setName(e.target.value)}
        />

        <input
          type="password"
          placeholder="Password"
          value={password}
          onChange={(e) => setPassword(e.target.value)}
        />

        <button onClick={handleLogin}>Login</button>
      </div>
    </div>
  );
}

export default Login;