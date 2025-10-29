package ma.projet.restclient.entities

import org.simpleframework.xml.ElementList
import org.simpleframework.xml.Root

@Root(name = "comptes", strict = false)
class CompteList {

    @field:ElementList(name = "compte", inline = true, required = false)
    var comptes: List<Compte>? = null

    // Constructeur par défaut
    constructor()

    // Constructeur avec paramètres
    constructor(comptes: List<Compte>?) {
        this.comptes = comptes
    }

    override fun toString(): String {
        return "CompteList{comptes=$comptes}"
    }
}
