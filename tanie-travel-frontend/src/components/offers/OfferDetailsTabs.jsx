import {useState} from 'react'
import PriceHistory from './PriceHistory.jsx'

function OfferDetailsTabs({offer}) {
    const [activeTab, setActiveTab] = useState('history')

    return (
        <section className="offer-details-tabs">
            <div className="offer-details-tabs__navigation">
                <button type="button" className={activeTab === 'hotel' ? 'active' : ''}
                        onClick={() => setActiveTab('hotel')}>
                    Hotel
                </button>
                <button type="button" className={activeTab === 'history' ? 'active' : ''}
                        onClick={() => setActiveTab('history')}>
                    Historia cen
                </button>
            </div>
            <div className="offer-details-tabs__content">
                {activeTab === 'hotel' && (
                    <div>
                        <h2>{offer.hotelName}</h2>
                        <p>Lokalizacja: {offer.destinationName}, {offer.countryName}</p>
                        {offer.hotelRating != null && <p>Ocena hotelu: {offer.hotelRating} / 5</p>}
                        {offer.roomType && <p>Typ pokoju: {offer.roomType}</p>}
                    </div>
                )}
                {activeTab === 'history' && <PriceHistory offer={offer}/>}
            </div>
        </section>

    )
}

export default OfferDetailsTabs