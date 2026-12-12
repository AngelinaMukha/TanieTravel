import {Link} from 'react-router'
import {CalendarCheck, ClipboardList, Search} from 'lucide-react'
import '../styles/dashboard.css'

function AgentPage({user}) {
    return (
        <main className="dashboard">
            <h1>Panel agenta</h1>
            <p>Witaj, {user.firstName} {user.lastName}!</p>

            <div className="dashboard-grid">

                <div className="dashboard-card">
                    <ClipboardList size={30}/>
                    <h2>Zapytania klientów</h2>
                    <p>Przeglądaj zapytania i proponuj oferty.</p>
                    <span className="dashboard-pending">W przygotowaniu</span>
                </div>

                <div className="dashboard-card">
                    <CalendarCheck size={30}/>
                    <h2>Rezerwacje klientów</h2>
                    <p>Zarządzaj rezerwacjami i ich statusami.</p>
                    <span className="dashboard-pending">W przygotowaniu</span>
                </div>

                <Link to="/search" className="dashboard-card">
                    <Search size={30}/>
                    <h2>Wyszukiwanie ofert</h2>
                    <p>Znajdź odpowiednie oferty dla klientów.</p>
                </Link>

            </div>

        </main>
    )
}

export default AgentPage