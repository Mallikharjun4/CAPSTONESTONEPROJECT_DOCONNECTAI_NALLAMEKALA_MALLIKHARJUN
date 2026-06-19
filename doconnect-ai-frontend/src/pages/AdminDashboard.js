import Navbar from "../components/Navbar";
import { Link } from "react-router-dom";

function AdminDashboard() {

return (
<> <Navbar />

```
  <div className="container mt-4">

    <h1>Admin Dashboard</h1>

    <div className="row">

      <div className="col-md-4">

        <div className="card p-3 shadow">

          <h4>User Management</h4>

          <p>
            View and manage platform users.
          </p>

          <Link
  to="/admin/users"
  className="btn btn-primary"
>
  Manage Users
</Link>

        </div>

      </div>

      <div className="col-md-4">

        <div className="card p-3 shadow">

          <h4>Role Management</h4>

          <p>
            Assign Admin and Moderator roles.
          </p>

        </div>

      </div>

      <div className="col-md-4">

        <div className="card p-3 shadow">

          <h4>Platform Analytics</h4>

          <p>
            View platform statistics.
          </p>

        </div>

      </div>

    </div>

  </div>

</>


);
}

export default AdminDashboard;
