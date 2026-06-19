import { useState } from "react";
import Navbar from "../components/Navbar";
import API from "../services/api";

function AskQuestion() {

  const [title, setTitle] = useState("");
  const [description, setDescription] = useState("");
  const [tags, setTags] = useState("");

  const submitQuestion = async (e) => {

    e.preventDefault();

    try {

      const response = await API.post("/questions", {
        title,
        description,
        tags
      });

      console.log(response.data);

      alert("Question Posted Successfully");

      setTitle("");
      setDescription("");
      setTags("");

    } catch (error) {

      console.error(error);

      alert("Error Posting Question");
    }
  };

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>Ask Question</h1>

        <form onSubmit={submitQuestion}>

          <div className="mb-3">
            <label className="form-label">
              Question Title
            </label>

            <input
              type="text"
              className="form-control"
              value={title}
              onChange={(e) => setTitle(e.target.value)}
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label">
              Question Description
            </label>

            <textarea
              rows="6"
              className="form-control"
              value={description}
              onChange={(e) => setDescription(e.target.value)}
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label">
              Tags
            </label>

            <input
              type="text"
              className="form-control"
              placeholder="spring,jwt,security"
              value={tags}
              onChange={(e) => setTags(e.target.value)}
            />
          </div>

          <button
            type="submit"
            className="btn btn-primary"
          >
            Post Question
          </button>

        </form>

      </div>
    </>
  );
}

export default AskQuestion;