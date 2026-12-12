import {Link, useParams} from 'react-router'
import {ArrowLeft, CalendarDays, Moon, PlaneTakeoff, Star, Utensils} from 'lucide-react'
import {useOfferDetails} from '../hooks/useOfferDetails.js'
import {formatDate, formatPrice} from '../utils/formatters.js'
import TravelerIcons from '../components/offers/TravelerIcons.jsx'
import OfferDetailsTabs from '../components/offers/OfferDetailsTabs.jsx'
import '../styles/offer-details.css'

function OfferDetailsPage() {
    const {offerId} = useParams()
    const {details, loading, error} = useOfferDetails(offerId)

    if (loading) {
        return <main className="offer-details-page">Ładowanie oferty...</main>
    }

    if (error || !details) {
        return <main className="offer-details-page">{error || 'Nie znaleziono oferty.'}</main>
    }

    const {offer} = details

    return (
        <main className="offer-details-page">
            <Link to="/" className="offer-details-back">
                <ArrowLeft size={18}/> Wróć do ofert
            </Link>
            <div className="offer-details-heading">

                <p>{offer.countryName} · {offer.destinationName}</p>
                <h1>{offer.hotelName}</h1>
                <div className="offer-details-stars">
                    {Array.from({length: offer.hotelStars}).map((_, index) => (
                        <Star key={index} size={20} fill="currentColor"/>
                    ))}
                </div>

            </div>
            <div className="offer-details-grid">
                <div className="offer-details-image">
                    {offer.hotelThumbnailUrl ? (
                        <img src={offer.hotelThumbnailUrl} alt={offer.hotelName}/>
                    ) : (
                        <span>Brak zdjęcia</span>
                    )}
                </div>

                <div className="offer-details-summary">
                    <h2>Szczegóły wyjazdu</h2>
                    <div className="offer-details-item">
                        <CalendarDays size={20}/>
                        <span>{formatDate(offer.departureDate)} – {formatDate(offer.returnDate)}</span>
                    </div>
                    <div className="offer-details-item">
                        <Moon size={20}/>
                        <span>{offer.nights} nocy</span>
                    </div>
                    <div className="offer-details-item">
                        <PlaneTakeoff size={20}/>
                        <span>Wylot z: {offer.departureCityName}</span>
                    </div>
                    <div className="offer-details-item">
                        <Utensils size={20}/>
                        <span>{offer.mealTypeName}</span>
                    </div>
                    <div className="offer-details-item">
                        <TravelerIcons adults={offer.adults} children={offer.children}/>
                    </div>
                    <p>Organizator: {offer.tourOperatorName}</p>
                    <div className="offer-details-price">
                        <span>Cena łącznie</span>
                        <strong>{formatPrice(offer.price, offer.currency)}</strong>
                    </div>
                </div>

            </div>

            <OfferDetailsTabs key={offer.id} offer={offer}/>

        </main>
    )
}

export default OfferDetailsPage