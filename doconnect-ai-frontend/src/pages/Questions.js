import { useEffect, useState } from "react";
import { Link } from "react-router-dom";
import Navbar from "../components/Navbar";
import API from "../services/api";

function Questions() {

const [questions, setQuestions] = useState([]);
const [search, setSearch] = useState("");

useEffect(() => {


API.get("/questions")
  .then((res) => {
    setQuestions(res.data);
  })
  .catch((err) => {
    console.log(err);
  });


}, []);

const filteredQuestions = questions.filter((q) =>
q.title?.toLowerCase()
.includes(search.toLowerCase())
);

return (
<> <Navbar />

```
  <div className="container mt-4">

    <h1>All Questions</h1>

    <input
      type="text"
      className="form-control mb-3"
      placeholder="Search Questions..."
      value={search}
      onChange={(e) =>
        setSearch(e.target.value)
      }
    />

    {filteredQuestions.map((question) => (

      <div
        key={question.id}
        className="card p-3 mb-3"
      >

        <h4>{question.title}</h4>

        <p>
          {question.description}
        </p>

        <p>
          <strong>Tags:</strong>{" "}
          {question.tags}
        </p>

        <Link
          to={`/question/${question.id}`}
          className="btn btn-primary"
        >
          View Details
        </Link>

      </div>

    ))}

  </div>
</>


);
}

export default Questions;
