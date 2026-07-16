import { FaSearch } from "react-icons/fa";
import { FiRefreshCw } from "react-icons/fi";
import { useState } from "react";
//import { getProblems } from "../services/api";

export default function Filters({onSearch}) {

  const [problemName, setProblemName] = useState("");
  const [difficulty, setDiffculty] = useState("");
  const [platform, setPlatform] = useState("");
  const [status, setStatus] = useState("");
  const [contest, setContest] = useState("");

  const filter = {problemName,difficulty, platform, status, contest};
  function uponReset(){
    setProblemName("");
    setDiffculty("");
    setPlatform("");
    setStatus("");
    setContest("");
  }

  return (
    <div className="bg-[#E7E1B1] p-4 md:p-8">
      {/* Search + Reset */}
      <div className="flex flex-col md:flex-row gap-3">
        <div className="bg-white rounded-lg p-2 flex items-center flex-1">
          <input
            type="text"
            placeholder="Search using name or platform code"
            className="flex-1 outline-none px-2"
            value={problemName}
            onChange={(e)=>setProblemName(e.target.value)}
          />

          <button type="submit" className="px-2" onClick={()=>onSearch(filter)}>
            <FaSearch size={15} color="#333" />
          </button>
        </div>

        <button className="flex items-center justify-center gap-2 bg-[#111FA2] text-white px-4 py-2 rounded-xl hover:bg-[#0d1785] transition"
           onClick={()=>{uponReset()}}>
          Reset
          <FiRefreshCw />
        </button>

        <button className="flex items-center justify-center gap-2 bg-[#111FA2] text-white px-4 py-2 rounded-xl hover:bg-[#0d1785] transition"
           onClick={()=>{onSearch({})}}>
          View All
          <FiRefreshCw />
        </button>
      </div>

      {/* Filters */}
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-4 gap-4 mt-4">
        <input
          type="text"
          placeholder="Platform"
          className="bg-white p-2 rounded-lg w-full"
          value={platform}
          onChange={(e)=>{setPlatform(e.target.value)}}
        />

        <select className="bg-white p-2 rounded-lg w-full" 
        value={difficulty}
        onChange={(e)=>{setDiffculty(e.target.value)}}>
          <option value="">Difficulty</option>
          <option value="easy">Easy</option>
          <option value="medium">Medium</option>
          <option value="hard">Hard</option>
        </select>

        <select className="bg-white p-2 rounded-lg w-full" 
        value={status}
        onChange={(e)=>{setStatus(e.target.value)}}>
          <option value="">Status</option>
          <option value="SOLVED">Solved</option>
          <option value="UNSOLVED">Unsolved</option>
          <option value="ATTEMPTED">Attempted</option>
          <option value="TODO">Todo</option>
        </select>

        <input
          type="text"
          placeholder="Contest"
          className="bg-white p-2 rounded-lg w-full"
          value={contest}
          onChange={(e)=>{setContest(e.target.value)}}
        />
      </div>
    </div>
  );
}