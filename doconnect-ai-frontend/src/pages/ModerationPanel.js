import Navbar from "../components/Navbar";

function ModerationPanel() {

  const reports = [
    {
      id: 1,
      content: "Spam content detected",
      status: "Pending"
    },
    {
      id: 2,
      content: "Toxic language detected",
      status: "Reviewed"
    }
  ];

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>AI Content Moderation Panel</h1>

        <table className="table table-bordered mt-4">

          <thead>

            <tr>
              <th>ID</th>
              <th>Content</th>
              <th>Status</th>
            </tr>

          </thead>

          <tbody>

            {reports.map((report) => (

              <tr key={report.id}>
                <td>{report.id}</td>
                <td>{report.content}</td>
                <td>{report.status}</td>
              </tr>

            ))}

          </tbody>

        </table>

      </div>
    </>
  );
}

export default ModerationPanel;