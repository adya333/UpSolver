import { useState, } from "react"
import { patchProblem, deleteProblem } from "../services/api";

export default function ProblemModal({problemClick,toggleModal,updateQuestionsUponDeletion, onProblemUpdated}) {

   const[statusChange, setStatusChange] = useState(problemClick?.status);
   const[notesChange, setNotesChange] = useState(problemClick?.notes);


  async function deleteRequest(id) {
     const response = await deleteProblem(id);
     await updateQuestionsUponDeletion(id);
     await toggleModal(id);
     console.log(response);
  }
   async function patchRequest(id, statusChange, notesChange)
   {
     const response = await patchProblem(id, statusChange,notesChange);
      setStatusChange(response.status);
      setNotesChange(response.notes);

      onProblemUpdated(response);
   }

  return (
   

    <div className="w-[95%] md:w-[70%] lg:w-[45%] xl:w-[40%] max-w-2xl bg-white border rounded-xl shadow-lg p-6 flex flex-col gap-6">

      <div>                                            
        <span className="text-sm text-gray-500">{problemClick?.problemCode}</span>
        <h2 className="text-2xl font-bold">{problemClick?.problemName}</h2>
        <button onClick={()=>{toggleModal()}}>close</button>
      </div>

      <div className="flex flex-col sm:flex-row justify-between gap-4">

        <select 
        value={statusChange}
        onChange={(e)=>{setStatusChange(e.target.value)}}
        className="border rounded-lg px-3 py-2">
          <option value="ATTEMPTED">Attempted</option>
          <option value="SOLVED">Solved</option>
          <option value="UNSOLVED">Unsolved</option>
        </select>

        <div>
          Difficulty: <span className="font-semibold">{problemClick?.difficulty}</span>
        </div>

      </div>

      <div className="flex flex-col sm:flex-row justify-between gap-4">

        <div>
          Platform: <span className="font-semibold">{problemClick?.platform}</span>
        </div>

        <div>
          Contest: <span className="font-semibold">{problemClick?.contest}</span>
        </div>

      </div>

      <div>
        URL:
        <a className="text-blue-600 underline ml-2">
          {problemClick?.url}
        </a>
      </div>

      <div>
        <textarea
          value={notesChange}
          onChange={(e)=>{setNotesChange(e.target.value)}}
         // placeholder="Enter Notes here..."
          className="w-full min-h-36 border rounded-lg p-3 resize-none"
        />
      </div>

      <div className="flex flex-col sm:flex-row gap-4">

        <button
          onClick={()=>{patchRequest(problemClick.problemId, statusChange, notesChange)}}
          className="flex-1 bg-[#0D530E] hover:bg-[#0A430B] transition-colors duration-200 px-4 py-2 rounded-xl text-[#E1DCC9] font-semibold shadow-md"
        >
          Save
        </button>

        <button
          onClick={()=>{deleteRequest(problemClick.problemId)}}
          className="flex-1 bg-[#D90000] hover:bg-[#B50000] transition-colors duration-200 px-4 py-2 rounded-xl text-[#E1DCC9] font-semibold shadow-md"
        >
          Delete Problem
        </button>

      </div>

    </div>
  );
}