import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import API from "../services/api";

function UserManagement() {

const [users, setUsers] = useState([]);

useEffect(() => {
loadUsers();
}, []);

const loadUsers = async () => {


try {

  const response =
    await API.get("/users");

  setUsers(response.data);

} catch (error) {

  console.log(error);
}


};

const deleteUser = async (id) => {


if (
  !window.confirm(
    "Delete this user?"
  )
) {
  return;
}

try {

  await API.delete(
    `/users/${id}`
  );

  alert(
    "User Deleted Successfully"
  );

  loadUsers();

} catch (error) {

  console.log(error);

  alert("Delete Failed");
}


};

const changeRole = async (
id,
role
) => {


try {

  await API.put(
    `/users/${id}/role?role=${role}`
  );

  alert(
    "Role Updated Successfully"
  );

  loadUsers();

} catch (error) {

  console.log(error);

  alert("Role Update Failed");
}


};

return (
<> <Navbar />


  <div className="container mt-4">

    <h1>User Management</h1>

    <table className="table table-bordered table-striped">

      <thead>

        <tr>

          <th>ID</th>
          <th>Username</th>
          <th>Email</th>
          <th>Role</th>
          <th>Actions</th>

        </tr>

      </thead>

      <tbody>

        {users.map((user) => (

          <tr key={user.id}>

            <td>{user.id}</td>

            <td>{user.username}</td>

            <td>{user.email}</td>

            <td>{user.role}</td>

            <td>

              <button
                className="btn btn-primary btn-sm me-2"
                onClick={() =>
                  changeRole(
                    user.id,
                    "USER"
                  )
                }
              >
                USER
              </button>

              <button
                className="btn btn-warning btn-sm me-2"
                onClick={() =>
                  changeRole(
                    user.id,
                    "MODERATOR"
                  )
                }
              >
                MODERATOR
              </button>

              <button
                className="btn btn-success btn-sm me-2"
                onClick={() =>
                  changeRole(
                    user.id,
                    "ADMIN"
                  )
                }
              >
                ADMIN
              </button>

              <button
                className="btn btn-danger btn-sm"
                onClick={() =>
                  deleteUser(user.id)
                }
              >
                DELETE
              </button>

            </td>

          </tr>

        ))}

      </tbody>

    </table>

  </div>
</>


);
}

export default UserManagement;
