import {Link, useParams} from 'react-router'
import {ArrowLeft} from 'lucide-react'
import {useTravelRequestDetails} from '../hooks/useTravelRequestDetails.js'
import TravelRequestCard from '../components/requests/TravelRequestCard.jsx'
import OfferCard from '../components/offers/OfferCard.jsx'
import {formatPrice} from '../utils/formatters.js'
import '../styles/travel-requests.css'

function TravelRequestDetailsPage({user}) {
    const {requestId} = useParams()
    const {request, offers, loading, error} = useTravelRequestDetails(user.id, requestId)

    if (loading) {
        return <main className="travel-requests-page">Ładowanie zapytania...</main>
    }

    if (error || !request) {
        return (<main className="travel-requests-page">
            <Link to="/my-requests">Wróć do moich zapytań</Link>
            <p className="request-error">{error || 'Nie znaleziono zapytania'}</p>
        </main>)
    }

    const today = new Date()
    today.setHours(0, 0, 0, 0)

    return (<main className="travel-requests-page">
        <Link to="/my-requests" className="request-back-link">
            <ArrowLeft size={18}/>
            Wróć do moich zapytań
        </Link>

        <h1>Zapytanie #{request.id}</h1>

        <TravelRequestCard request={request} showDetails={false}/>

        <section className="recommended-offers">
            <h2>Polecane oferty ({offers.length})</h2>

            {offers.length === 0 && (<p>Brak polecanych ofert.</p>)}

            <div className="recommended-offers-grid">
                {offers.map(offer => {
                    const departureDate = new Date(offer.departureDate + 'T00:00:00')
                    const available = offer.active && departureDate >= today

                    return available ? (<OfferCard key={offer.id} offer={offer}/>) : (
                        <article key={offer.id} className="unavailable-offer">
                            <h3>{offer.hotelName}</h3>
                            <p>{offer.destinationName}, {offer.countryName}</p>
                            <strong>{formatPrice(offer.price, offer.currency)}</strong>
                            <p className="request-error"> Oferta jest już niedostępna</p>
                        </article>)
                })}
            </div>
        </section>
    </main>)
}

export default TravelRequestDetailsPage