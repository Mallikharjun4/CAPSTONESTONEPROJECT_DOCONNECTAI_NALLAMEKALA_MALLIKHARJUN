import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import API from "../services/api";

function Dashboard() {

  const [data, setData] = useState({
    totalUsers: 0,
    totalQuestions: 0,
    totalAnswers: 0,
    activeUsers: 0
  });

  useEffect(() => {

    API.get("/analytics/dashboard")
      .then((response) => {
        setData(response.data);
      })
      .catch((error) => {
        console.log(error);
      });

  }, []);

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>DoConnect AI Dashboard</h1>

        <hr />

        <div className="row">

          <div className="col-md-3">
            <div className="card p-3">
              <h4>Questions</h4>
              <h2>{data.totalQuestions}</h2>
            </div>
          </div>

          <div className="col-md-3">
            <div className="card p-3">
              <h4>Answers</h4>
              <h2>{data.totalAnswers}</h2>
            </div>
          </div>

          <div className="col-md-3">
            <div className="card p-3">
              <h4>Users</h4>
              <h2>{data.totalUsers}</h2>
            </div>
          </div>

          <div className="col-md-3">
            <div className="card p-3">
              <h4>Active Users</h4>
              <h2>{data.activeUsers}</h2>
            </div>
          </div>

        </div>

      </div>
    </>
  );
}

export default Dashboard;