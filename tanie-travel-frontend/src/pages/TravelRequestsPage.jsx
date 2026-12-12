import {useCatalog} from '../hooks/useCatalog.js'
import {useTravelRequests} from '../hooks/useTravelRequests.js'
import TravelRequestForm from '../components/requests/TravelRequestForm.jsx'
import TravelRequestCard from '../components/requests/TravelRequestCard.jsx'
import '../styles/travel-requests.css'

function TravelRequestsPage({user}) {
    const catalog = useCatalog()
    const {requests, loading, error, createRequest} = useTravelRequests(user.id)

    return (
        <main className="travel-requests-page">
            <h1>Moje zapytania</h1>
            <p className="travel-requests-description">
                Opisz swój wymarzony wyjazd, a pomożemy Ci znaleźć odpowiednią ofertę.
            </p>

            <TravelRequestForm
                departureCities={catalog.departureCities}
                destinations={catalog.destinations}
                disabled={catalog.loading || Boolean(catalog.error) || loading}
                onCreate={createRequest}
            />

            {catalog.error && <p className="request-error">{catalog.error}</p>}

            <section className="travel-requests-list">
                <h2>Twoje zapytania ({requests.length})</h2>

                {loading && <p>Ładowanie zapytań...</p>}
                {error && <p className="request-error">{error}</p>}

                {!loading && !error && requests.length === 0 && (
                    <p>Nie masz jeszcze żadnych zapytań.</p>
                )}

                {requests.map(request => (
                    <TravelRequestCard key={request.id} request={request}/>
                ))}
            </section>
        </main>
    )
}

export default TravelRequestsPage