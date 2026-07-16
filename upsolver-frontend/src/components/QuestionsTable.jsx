//import questions from "../assets/questions";
import { FaCheckCircle, FaMinus } from "react-icons/fa";
import { BiDisc } from "react-icons/bi";

const difficultyColours = {
  EASY: "text-green-600",
  MEDIUM: "text-yellow-500",
  HARD: "text-red-600",
};

const statusColours = {
  SOLVED: <FaCheckCircle className="text-green-600 text-xl" />,
  ATTEMPTED: <BiDisc className="text-yellow-500 text-xl" />,
  UNSOLVED: <FaMinus className="text-red-500 text-xl" />,
};

export default function QuestionsTable({questions, handleRowClick}) {
  return (
    <div className="overflow-x-auto rounded-lg shadow-sm">
      <table className="w-full min-w-[850px] border-collapse">
        <thead>
          <tr>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-center">
              Problem ID
            </th>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-left">
              Problem
            </th>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-center">
              Difficulty
            </th>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-center">
              Platform
            </th>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-center">
              Status
            </th>
            <th className="bg-[#E7E1B1] border-b border-gray-300 px-4 py-3 text-center">
              Contest
            </th>
          </tr>
        </thead>

        <tbody>
          {questions.map((question) => (
            <tr
              key={question.problemId}
              className="text-center hover:bg-gray-50 transition-colors border-b border-gray-200"
              onClick={()=>{handleRowClick(question)}}
            >
              <td className="px-4 py-3">{question.problemId}</td>

              <td className="px-4 py-3 text-left whitespace-nowrap">
                {question.problemName}
              </td>

              <td
                className={`px-4 py-3 font-bold ${
                  difficultyColours[question.difficulty]
                }`}
              >
                {question.difficulty}
              </td>

              <td className="px-4 py-3">
                {question.platform}
              </td>

              <td className="px-4 py-3">
                <div className="flex justify-center items-center">
                  {statusColours[question.status]}
                </div>
              </td>

              <td className="px-4 py-3 whitespace-nowrap">
                {question.contest}
              </td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}