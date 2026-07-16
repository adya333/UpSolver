import { useState } from "react";
import { HiMenu, HiX } from "react-icons/hi";

export default function Navbar() {
  const [isOpen, setIsOpen] = useState(false);

  return (
    <nav className="bg-[#0D530E] text-[#E1DCC9] font-bold">
      <div className="h-14 px-4 flex items-center justify-between">
        <h1 className="text-xl">Upsolver</h1>

        {/* Desktop Menu */}
        <div className="hidden md:flex items-center gap-6">
          <a href="" className="hover:text-white transition">
            Solve
          </a>
          <a href="" className="hover:text-white transition">
            Dashboard
          </a>
          <button className="bg-[#E7E1B1] text-[#0D530E] px-3 py-1 rounded-lg hover:bg-[#d8d19d] transition">
            Login / Sign Up
          </button>
        </div>

        {/* Mobile Hamburger */}
        <button
          className="md:hidden"
          onClick={() => setIsOpen(!isOpen)}
        >
          {isOpen ? <HiX size={28} /> : <HiMenu size={28} />}
        </button>
      </div>

      {/* Mobile Menu */}
      {isOpen && (
        <div className="md:hidden flex flex-col px-4 pb-4 gap-3">
          <a href="" className="hover:text-white transition">
            Solve
          </a>

          <a href="" className="hover:text-white transition">
            Dashboard
          </a>

          <button className="bg-[#E7E1B1] text-[#0D530E] px-3 py-2 rounded-lg w-full">
            Login / Sign Up
          </button>
        </div>
      )}
    </nav>
  );
}