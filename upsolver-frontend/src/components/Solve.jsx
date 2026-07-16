import Navbar from "../components/Navbar";
import Syncbutton from "../components/Syncbutton";
import Filters from "../components/Filters";
import QuestionsTable from "../components/QuestionsTable";
import ProblemModal from "../components/ProblemModal";
import { getProblems, syncLeetcode } from "../services/api";
import { useEffect, useState } from "react";
import Pagination from "./Pagination";




export default function Solve() {
   const [questions, setQuestions] = useState([]);
   const [problemClick, setProblemClick] = useState(null);
   const [modalOpen, setModalOpen] = useState(false);
    
   //Pagination
   const[currentPage, setCurrentPage] = useState(1);
   //const[paginatedQuestions, setPaginatedQuestions] = useState([]);
   const pageSize = 5;
   const totalPages = Math.ceil(questions.length / pageSize);

   const start = (currentPage-1)*pageSize;
   const end = start + pageSize;
   const paginatedQuestions = questions.slice(start,end);

   async function updateCurrentPage(index)
   {
      setCurrentPage(index);     
   }





   
   async function updateQuestionsUponDeletion(id){


     setQuestions(prevQuestions =>
    prevQuestions.filter(question => question.problemId !== id)
  );

   }
   async function toggleModal()
   {
    setModalOpen(false);
   }
   async function handleRowClick(problemClicked)
   {
      console.log(problemClicked);
      setProblemClick(problemClicked);
      setModalOpen(true);
   }
   async function leetcodeSyncing()
   {
    try{
       
      const data = await syncLeetcode();
      setQuestions(data);
     
    }
    catch(error)
    {
     
      console.log(error);
    }
    
   }
   async function handleSearch(filter)
   {
    console.log(filter);
    try{
      const data = await getProblems(filter);
      setQuestions(data);
    }
    catch(error)
    {
      console.log(error);
    }
   }
    useEffect(()=>{
    async function fetchQuestions(){
        try{
            const data = await getProblems();
            setQuestions(data);
        }
        catch(error)
        {
            console.log(error);
        }
    }
    fetchQuestions();
}, []);
  return (
    <div className="min-h-screen bg-[#F7F7F2]">
      <Navbar />

      <main className="max-w-7xl mx-auto px-4 md:px-6 py-6">

        {/* Page Heading + Sync Button */}
        <div className="flex justify-between items-center mb-6">
          <div>
            <h1 className="text-3xl font-bold text-[#0D530E]">
              Problem Set
            </h1>
            <p className="text-gray-600 mt-1">
              Track and manage your coding journey.
            </p>
          </div>

          <Syncbutton onSync={leetcodeSyncing} />
        </div>

        {/* Filters */}
        <div className="mb-6">
          <Filters onSearch={handleSearch}/>
        </div>

        {/* Questions Table */}
        <QuestionsTable questions={paginatedQuestions} handleRowClick={handleRowClick}/>
        <Pagination totalPages={totalPages} updateCurrentPage={updateCurrentPage} currentPage={currentPage} />
      </main>

      {modalOpen && problemClick && 
      
       <div
        className="fixed inset-0 bg-black/40 flex justify-center items-center z-50"
    >
      <ProblemModal key={problemClick.problemId} toggleModal={toggleModal} updateQuestionsUponDeletion={updateQuestionsUponDeletion} problemClick={problemClick}
       onProblemUpdated={(updatedProblem) => {

        setQuestions(prev =>
            prev.map(problem =>
                problem.problemId === updatedProblem.problemId
                    ? updatedProblem
                    : problem
            )
        );

        setProblemClick(updatedProblem);
    }}
      />
      </div>
      
      }
    </div>
  );
}


