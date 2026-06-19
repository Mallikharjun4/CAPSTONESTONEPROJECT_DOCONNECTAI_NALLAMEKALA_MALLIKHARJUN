import Navbar from "../components/Navbar";

function AdminPanel() {

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>Admin Dashboard</h1>

        <div className="card p-4">

          <h4>Admin Controls</h4>

          <p>
            Manage Users
          </p>

          <p>
            Manage Roles
          </p>

          <p>
            View System Statistics
          </p>

        </div>

      </div>
    </>
  );
}

export default AdminPanel;