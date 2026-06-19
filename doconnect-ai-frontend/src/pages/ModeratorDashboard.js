import Navbar from "../components/Navbar";

function ModeratorDashboard() {

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>Moderator Dashboard</h1>

        <div className="row">

          <div className="col-md-4">

            <div className="card p-3 shadow">

              <h4>Moderation Queue</h4>

              <p>
                Review flagged content.
              </p>

            </div>

          </div>

          <div className="col-md-4">

            <div className="card p-3 shadow">

              <h4>Toxic Content Alerts</h4>

              <p>
                Monitor harmful discussions.
              </p>

            </div>

          </div>

          <div className="col-md-4">

            <div className="card p-3 shadow">

              <h4>Spam Detection</h4>

              <p>
                Review spam reports.
              </p>

            </div>

          </div>

        </div>

      </div>
    </>
  );
}

export default ModeratorDashboard;