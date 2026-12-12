import { useCatalog } from '../hooks/useCatalog.js'
import { useOffers } from '../hooks/useOffers.js'
import HeroSearch from '../components/search/HeroSearch.jsx'
import OffersSection from '../components/offers/OffersSection.jsx'

function HomePage() {
    const catalog = useCatalog()
    const offersData = useOffers()

    function handleSearch(filters) {
        offersData.loadOffers(filters)
    }

    return (
        <main>
            <HeroSearch departureCities={catalog.departureCities} destinations={catalog.destinations}
                        loading={catalog.loading} error={catalog.error} onSearch={handleSearch}/>
            <OffersSection offers={offersData.offers} totalElements={offersData.totalElements}
                           loading={offersData.loading} error={offersData.error} isHotOffers={offersData.isHotOffers}/>
        </main>
    )
}

export default HomePage