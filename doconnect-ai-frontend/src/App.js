import {
BrowserRouter,
Routes,
Route
} from "react-router-dom";

import Login from "./pages/Login";
import Register from "./pages/Register";
import Dashboard from "./pages/Dashboard";
import Analytics from "./pages/Analytics";
import ChatRoom from "./pages/ChatRoom";
import AskQuestion from "./pages/AskQuestion";
import QuestionDetails from "./pages/QuestionDetails";
import ModerationPanel from "./pages/ModerationPanel";
import Questions from "./pages/Questions";
import AdminDashboard from "./pages/AdminDashboard";
import ModeratorDashboard from "./pages/ModeratorDashboard";
import UserManagement from "./pages/UserManagement";

import ProtectedRoute from "./components/ProtectedRoute";
import { AuthProvider } from "./context/AuthContext";

function App() {

return ( <AuthProvider>


  <BrowserRouter>

    <Routes>
      <Route
  path="/admin/users"
  element={
    <ProtectedRoute
      allowedRoles={["ADMIN"]}
    >
      <UserManagement />
    </ProtectedRoute>
  }
/>
<Route
  path="/questions"
  element={
    <ProtectedRoute
      allowedRoles={[
        "USER",
        "MODERATOR",
        "ADMIN"
      ]}
    >
      <Questions />
    </ProtectedRoute>
  }
/>
      <Route
        path="/"
        element={<Login />}
      />

      <Route
        path="/register"
        element={<Register />}
      />

      <Route
        path="/dashboard"
        element={
          <ProtectedRoute
            allowedRoles={[
              "USER",
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <Dashboard />
          </ProtectedRoute>
        }
      />

      <Route
        path="/analytics"
        element={
          <ProtectedRoute
            allowedRoles={[
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <Analytics />
          </ProtectedRoute>
        }
      />

      <Route
        path="/chat"
        element={
          <ProtectedRoute
            allowedRoles={[
              "USER",
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <ChatRoom />
          </ProtectedRoute>
        }
      />

      <Route
        path="/ask"
        element={
          <ProtectedRoute
            allowedRoles={[
              "USER",
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <AskQuestion />
          </ProtectedRoute>
        }
      />

      <Route
        path="/question/:id"
        element={
          <ProtectedRoute
            allowedRoles={[
              "USER",
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <QuestionDetails />
          </ProtectedRoute>
        }
      />

      <Route
        path="/moderation"
        element={
          <ProtectedRoute
            allowedRoles={[
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <ModerationPanel />
          </ProtectedRoute>
        }
      />

      <Route
        path="/moderator"
        element={
          <ProtectedRoute
            allowedRoles={[
              "MODERATOR",
              "ADMIN"
            ]}
          >
            <ModeratorDashboard />
          </ProtectedRoute>
        }
      />

      <Route
        path="/admin"
        element={
          <ProtectedRoute
            allowedRoles={[
              "ADMIN"
            ]}
          >
            <AdminDashboard />
          </ProtectedRoute>
        }
      />

    </Routes>

  </BrowserRouter>

</AuthProvider>


);
}

export default App;
