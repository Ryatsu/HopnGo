import { CarFront, MapPin, ShieldCheck, ArrowRight} from "lucide-react";
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
function PassengerHome() {
  const navigate = useNavigate();


  return (
    <div className="grid items-center gap-10 lg:grid-cols-2">

      <div>
        <p className="font-semibold text-blue-600">
          WELCOME TO HOP'NGO
        </p>

        <h1 className="mt-4 text-4xl font-bold leading-tight text-slate-900 md:text-5xl">
          Your ride,
          <span className="text-blue-600"> your way.</span>
        </h1>

        <p className="mt-5 max-w-lg leading-7 text-slate-500">
          Book a ride, choose your destination, and let Hop'nGo
          take you where you need to go.
        </p>

        <div className="mt-8 space-y-4">
          <div className="flex items-center gap-3">
            <MapPin className="text-blue-600" />
            <span className="text-slate-700">
              Convenient pickup and destination selection
            </span>
          </div>

          <div className="flex items-center gap-3">
            <CarFront className="text-blue-600" />
            <span className="text-slate-700">
              Driver assignment and ride tracking
            </span>
          </div>

          <div className="flex items-center gap-3">
            <ShieldCheck className="text-blue-600" />
            <span className="text-slate-700">
              Simple and convenient ride management
            </span>
          </div>
        </div>
      </div>

      <div className="rounded-2xl border border-slate-200 bg-white p-8 shadow-lg">
        <div className="flex items-center gap-3">
          <div className="rounded-xl bg-blue-100 p-3 text-blue-600">
            <CarFront size={28} />
          </div>

          <div className="flex items-center gap-4">
            <h2 className="text-xl items-center font-center text-slate-900">
              Your next journey starts here.
            </h2>
            <button
              onClick={() => navigate("/passenger/book-ride")}
              className="flex gap-2 rounded-lg bg-white px-5 py-3 font-semibold text-blue-600 transition hover:bg-blue-50"
            >
              Book a Ride
              <ArrowRight size={18} />
            </button>
          </div>
        </div>

      </div>

    </div>
  );
}

export default PassengerHome;