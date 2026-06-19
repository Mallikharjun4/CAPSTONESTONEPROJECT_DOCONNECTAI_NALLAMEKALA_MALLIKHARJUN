import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import Navbar from "../components/Navbar";
import API from "../services/api";

function QuestionDetails() {
  const { id } = useParams();

  const [question, setQuestion] = useState({});
  const [answers, setAnswers] = useState([]);
  const [answerText, setAnswerText] = useState("");

  useEffect(() => {
    // 1. Define the functions inside the effect
    const loadQuestion = () => {
      API.get(`/questions/${id}`)
        .then((res) => {
          setQuestion(res.data);
        })
        .catch((err) => console.log(err));
    };

    const loadAnswers = () => {
      API.get(`/answers/${id}`)
        .then((res) => {
          setAnswers(res.data);
        })
        .catch((err) => console.log(err));
    };

    // 2. Call them immediately
    loadQuestion();
    loadAnswers();
  }, [id]); // id is now the only required dependency

  // Since postAnswer needs to refresh answers, we can make a standalone 
  // fetch function for it, or just use a localized reload here:
  const postAnswer = async () => {
    if (!answerText.trim()) {
      alert("Please enter an answer");
      return;
    }

    try {
      await API.post("/answers", {
        questionId: id,
        content: answerText,
      });

      alert("Answer Posted Successfully");
      setAnswerText("");

      // Re-fetch answers directly after a successful post
      API.get(`/answers/${id}`)
        .then((res) => setAnswers(res.data))
        .catch((err) => console.log(err));

    } catch (error) {
      console.log(error);
      alert("Failed to post answer");
    }
  };

  return (
    <>
      <Navbar />
      <div className="container mt-4">
        <div className="card p-4 mb-4">
          <h2>{question.title}</h2>
          <p>{question.description}</p>
          <p>
            {/* Minor Note: If question.tags is an array, you might want to format it like question.tags.join(', ') so it reads nicely */}
            <strong>Tags:</strong> {question.tags}
          </p>
        </div>

        <div className="card p-4 mb-4">
          <h4>Post Your Answer</h4>
          <textarea
            rows="5"
            className="form-control"
            value={answerText}
            onChange={(e) => setAnswerText(e.target.value)}
          />
          <button className="btn btn-success mt-3" onClick={postAnswer}>
            Post Answer
          </button>
        </div>

        <h3>Answers</h3>
        {answers.length === 0 && <p>No answers yet.</p>}

        {answers.map((answer) => (
          <div key={answer.id} className="card p-3 mb-3">
            <p>{answer.content}</p>
            <small>{answer.createdAt}</small>
          </div>
        ))}
      </div>
    </>
  );
}

export default QuestionDetails;