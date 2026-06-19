import { useEffect, useState } from "react";
import Navbar from "../components/Navbar";
import API from "../services/api";

function Analytics() {

  const [trendingTopics, setTrendingTopics] = useState([]);
  const [engagement, setEngagement] = useState({
    totalQuestions: 0,
    totalAnswers: 0,
    activeUsers: 0,
    totalUsers: 0
  });

  const [sentiment, setSentiment] = useState({
    positive: 0,
    neutral: 0,
    negative: 0
  });

  useEffect(() => {

    API.get("/analytics/trending-topics")
      .then((res) => setTrendingTopics(res.data))
      .catch((err) => console.log(err));

    // CHANGED HERE
    API.get("/analytics/dashboard")
      .then((res) => {
        console.log("Dashboard:", res.data);
        setEngagement(res.data);
      })
      .catch((err) => console.log(err));

    API.get("/analytics/sentiment")
      .then((res) => setSentiment(res.data))
      .catch((err) => console.log(err));

  }, []);

  return (
    <>
      <Navbar />

      <div className="container mt-4">

        <h1>Analytics Dashboard</h1>

        <hr />

        <div className="row">

          <div className="col-md-4">
            <div className="card p-3">
              <h4>Trending Topics</h4>

              <ul>
                {trendingTopics.map((topic, index) => (
                  <li key={index}>{topic}</li>
                ))}
              </ul>

            </div>
          </div>

          <div className="col-md-4">
            <div className="card p-3">
              <h4>Engagement Metrics</h4>

              <p>
                Total Questions: <strong>{engagement.totalQuestions}</strong>
              </p>

              <p>
                Total Answers: <strong>{engagement.totalAnswers}</strong>
              </p>

              <p>
                Active Users: <strong>{engagement.activeUsers}</strong>
              </p>

              <p>
                Total Users: <strong>{engagement.totalUsers}</strong>
              </p>

            </div>
          </div>

          <div className="col-md-4">
            <div className="card p-3">
              <h4>AI Sentiment Analysis</h4>

              <p>
                Positive: <strong>{sentiment.positive}</strong>
              </p>

              <p>
                Neutral: <strong>{sentiment.neutral}</strong>
              </p>

              <p>
                Negative: <strong>{sentiment.negative}</strong>
              </p>

            </div>
          </div>

        </div>

      </div>
    </>
  );
}

export default Analytics;