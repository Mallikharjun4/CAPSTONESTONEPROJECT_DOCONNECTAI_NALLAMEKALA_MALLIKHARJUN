import { Link, useNavigate } from "react-router-dom";

function Navbar() {

const role = localStorage.getItem("role");
const navigate = useNavigate();

const logout = () => {


localStorage.removeItem("token");
localStorage.removeItem("role");

navigate("/");


};

return (


<nav className="navbar navbar-expand-lg navbar-dark bg-dark">

  <div className="container">

    <Link
      className="navbar-brand"
      to="/dashboard"
    >
      DoConnect AI
    </Link>

    <div className="navbar-nav">

      <Link
        className="nav-link"
        to="/dashboard"
      >
        Dashboard
      </Link>

      <Link
        className="nav-link"
        to="/ask"
      >
        Ask Question
      </Link>

      <Link
        className="nav-link"
        to="/chat"
      >
        Chat Room
      </Link>

      {(role === "MODERATOR" ||
        role === "ADMIN") && (

        <Link
          className="nav-link"
          to="/analytics"
        >
          Analytics
        </Link>
      )}

      {(role === "MODERATOR" ||
        role === "ADMIN") && (

        <Link
          className="nav-link"
          to="/moderator"
        >
          Moderation
        </Link>
      )}

      {role === "ADMIN" && (

        <Link
          className="nav-link"
          to="/admin"
        >
          Admin
        </Link>
        
      )}

      <Link
  className="nav-link"
  to="/questions"
>
  Questions
</Link>

      <button
        className="btn btn-danger btn-sm ms-3"
        onClick={logout}
      >
        Logout
      </button>

    </div>

  </div>

</nav>


);
}

export default Navbar;
