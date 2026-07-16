export default function Pagination({totalPages, updateCurrentPage, currentPage}) {
 
   return (
    <div className="flex items-center justify-center gap-2 mt-6">
      {Array.from({ length: totalPages }, (_, index) => (
        <button
          key={index}
          className={`w-10 h-10 rounded-lg border ${ currentPage === index+1
        ? "bg-blue-600 text-white"
        : "bg-white"}`}
          onClick={()=>{updateCurrentPage(index+1)}}
        >
          {index + 1}
        </button>
      ))}
    </div>
  );
}