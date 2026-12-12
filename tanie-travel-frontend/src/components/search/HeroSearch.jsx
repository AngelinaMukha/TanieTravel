import SearchForm from './SearchForm.jsx'

import '../../styles/search.css'

import {PlaneTakeoff} from 'lucide-react'

function HeroSearch({departureCities,
                        destinations,
                        loading,
                        error,
                        onSearch}) {
    return (
        <section className="hero" id="search">
            <div className="hero__inner">
                <div className="hero__content">
                    <div className="hero__badge">
                        <PlaneTakeoff size={16} strokeWidth={2.2}/>
                        Porównywarka ofert wakacyjnych
                    </div>

                    <h1>
                        Znajdź wakacje w najlepszej cenie.
                    </h1>

                    <p>Porównuj oferty biur podróży, sprawdzaj ceny i wybierz idealny moment na rezerwację.</p>
                </div>

                <div className="hero__search-panel">
                    <SearchForm departureCities={departureCities}
                        destinations={destinations}
                        loading={loading}
                        onSearch={onSearch}/>

                    {error && (
                        <p className="error-message">
                            {error}
                        </p>
                    )}
                </div>
            </div>
        </section>
    )
}

export default HeroSearch