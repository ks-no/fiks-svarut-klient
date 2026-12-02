package no.ks.svarut.klient.forsendelse.send.v3.builders

import io.kotest.assertions.asClue
import io.kotest.assertions.throwables.shouldThrow
import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.nulls.beNull
import io.kotest.matchers.should
import io.kotest.matchers.shouldBe
import no.ks.fiks.svarut.forsendelse.send.model.v3.*
import java.time.OffsetDateTime
import java.util.*

class PersonForsendelseBuilderTest : StringSpec({

    "Mottaker skal være påkrevd" {
        shouldThrow<IllegalArgumentException> { PersonForsendelseBuilder().tittel(UUID.randomUUID().toString()).build() }.asClue {
            it.message shouldBe "Mottaker er ikke satt"
        }
    }

    "Tittel skal være påkrevd" {
        shouldThrow<IllegalArgumentException> { PersonForsendelseBuilder().mottaker(randomMottaker()).build() }.asClue {
            it.message shouldBe "Tittel er ikke satt"
        }
    }

    "Setter bare påkrevde felter" {
        val mottaker = randomMottaker()
        val tittel = UUID.randomUUID().toString()

        PersonForsendelseBuilder()
            .mottaker(mottaker)
            .tittel(tittel)
            .build()
            .asClue {
                it.mottaker shouldBe mottaker
                it.tittel shouldBe tittel
                it.eksponertFor should beNull()
                it.avgivendeSystem should beNull()
                it.avgivendeSystemAktor should beNull()
                it.konteringskode should beNull()
                it.kunDigitalLevering shouldBe false
                it.kryptert shouldBe false
                it.utskriftskonfigurasjon should beNull()
                it.sikkerhetsniva shouldBe Sikkerhetsniva.BETYDELIG
                it.svarSendesTil should beNull()
                it.svarPaForsendelseId should beNull()
                it.dpiKonfigurasjon should beNull()
                it.dokumenter should beNull()
                it.lenker should beNull()
                it.eksternReferanse should beNull()
                it.kanSvareViaEdialog shouldBe false
                it.korrelasjonsid should beNull()
                it.signering should beNull()
            }
    }

    "Setter alle felter" {
        val mottaker = randomMottaker()
        val tittel = UUID.randomUUID().toString()
        val eksponertFor = setOf(UUID.randomUUID().toString(), UUID.randomUUID().toString())
        val avgivendeSystem = UUID.randomUUID().toString()
        val konteringskode = UUID.randomUUID().toString()
        val kunDigitalLevering = Random().nextBoolean()
        val kryptert = Random().nextBoolean()
        val utskriftskonfigurasjon = Utskriftskonfigurasjon(tosidig = Random().nextBoolean())
        val svarSendesTil = SvarSendesTil(
            navn = UUID.randomUUID().toString(),
            type = SvarSendesTil.Type.entries.random(),
            digitalId = UUID.randomUUID().toString(),
            adresse = randomAdresse(),
        )
        val svarPaForsendelseId = UUID.randomUUID()
        val dokumenter = (1..Random().nextInt(2, 10)).map {
            PersonForsendelseDokumenterInner(
                filnavn = UUID.randomUUID().toString(),
                mimeType = UUID.randomUUID().toString(),
                giroarkSide = Random().nextInt(1, 10),
                skalSigneres = Random().nextBoolean(),
                skalEkskluderesFraUtskrift = Random().nextBoolean(),
            )
        }
        val lenker = (1..Random().nextInt(2, 10)).map {
            Lenke(url = UUID.randomUUID().toString(), tekst = UUID.randomUUID().toString(), ledetekst = UUID.randomUUID().toString())
        }
        val eksternReferanse = UUID.randomUUID().toString()
        val korrelasjonsid = UUID.randomUUID().toString()
        val kanSvareViaEdialog = Random().nextBoolean()
        val signering = PersonForsendelseSignering(
            signeringUtloper = OffsetDateTime.now().plusDays(1),
            signaturType = PersonForsendelseSignering.SignaturType.entries.random(),
        )
        val bestillApningskvittering = Random().nextBoolean()

        PersonForsendelseBuilder()
            .mottaker(mottaker)
            .tittel(tittel)
            .eksponertFor(eksponertFor)
            .avgivendeSystem(avgivendeSystem)
            .konteringskode(konteringskode)
            .kunDigitalLevering(kunDigitalLevering)
            .kryptert(kryptert)
            .utskriftskonfigurasjon(utskriftskonfigurasjon)
            .svarSendesTil(svarSendesTil)
            .svarPaForsendelseId(svarPaForsendelseId)
            .dokumenter(dokumenter)
            .lenker(lenker)
            .eksternReferanse(eksternReferanse)
            .korrelasjonsid(korrelasjonsid)
            .kanSvareViaEdialog(kanSvareViaEdialog)
            .signering(signering)
            .dpiKonfigurasjon(PersonForsendelseDpiKonfigurasjon(bestillApningskvittering))
            .build()
            .asClue {
                it.mottaker shouldBe mottaker
                it.tittel shouldBe tittel
                it.eksponertFor shouldBe eksponertFor
                it.avgivendeSystem shouldBe avgivendeSystem
                it.konteringskode shouldBe konteringskode
                it.kunDigitalLevering shouldBe kunDigitalLevering
                it.kryptert shouldBe kryptert
                it.utskriftskonfigurasjon shouldBe utskriftskonfigurasjon
                it.svarSendesTil shouldBe svarSendesTil
                it.svarPaForsendelseId shouldBe svarPaForsendelseId
                it.dokumenter shouldBe dokumenter
                it.lenker shouldBe lenker
                it.eksternReferanse shouldBe eksternReferanse
                it.korrelasjonsid shouldBe korrelasjonsid
                it.kanSvareViaEdialog shouldBe kanSvareViaEdialog
                it.signering shouldBe signering
                it.dpiKonfigurasjon?.bestillApningskvittering shouldBe bestillApningskvittering
            }
    }

})

private fun randomAdresse() = Adresse(
    adresselinje1 = UUID.randomUUID().toString(),
    adresselinje2 = UUID.randomUUID().toString(),
    adresselinje3 = UUID.randomUUID().toString(),
    poststed = UUID.randomUUID().toString(),
    postnummer = UUID.randomUUID().toString(),
    landkode = "NO",
)

private fun randomMottaker() = Mottaker(
    navn = UUID.randomUUID().toString(),
    digitalId = UUID.randomUUID().toString(),
    adresse = randomAdresse(),
)
