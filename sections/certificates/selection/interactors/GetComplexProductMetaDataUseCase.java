package com.moneyfarm.sections.certificates.selection.interactors;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import io.sentry.protocol.Message;
import io.sentry.protocol.Request;
import java.math.BigDecimal;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GetComplexProductMetaDataUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0005\b\t\n\u000b\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002¨\u0006\r"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "", "<init>", "()V", "invoke", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "certificateInstrument", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "CertificateMetaData", "BondMetaData", "ComplexProductCommon", "Meta", "OutcomeType", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class GetComplexProductMetaDataUseCase {
    public static final int $stable = 0;

    /* compiled from: GetComplexProductMetaDataUseCase.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0006R\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0006R\u001a\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0006R\u0012\u0010\u0014\u001a\u00020\u0015X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u0004\u0018\u00010\u0019X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0006¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$BondMetaData;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "issuerPrice", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "", "getIssuerPrice", "()Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "issuerCountry", "", "getIssuerCountry", "()Ljava/lang/String;", "redemptionPrice", "getRedemptionPrice", "nominalAmount", "", "getNominalAmount", "lotSize", "getLotSize", "structuringCost", "getStructuringCost", "dayCountConvention", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "getDayCountConvention", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$BondDayCountConvention;", "interestType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "getInterestType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InterestType;", "annualYield", "Ljava/math/BigDecimal;", "getAnnualYield", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface BondMetaData extends ComplexProductCommon {
        Meta<BigDecimal> getAnnualYield();

        DetailedInstrumentEntity.BondDayCountConvention getDayCountConvention();

        DetailedInstrumentEntity.InterestType getInterestType();

        String getIssuerCountry();

        Meta<Float> getIssuerPrice();

        Meta<Double> getLotSize();

        Meta<Double> getNominalAmount();

        Meta<Float> getRedemptionPrice();

        Meta<Float> getStructuringCost();
    }

    /* compiled from: GetComplexProductMetaDataUseCase.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u0004\u0018\u00010\fX¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u0014X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0006R\u001a\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0006¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$CertificateMetaData;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "barrierLevel", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "", "getBarrierLevel", "()Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "memoryFeature", "", "getMemoryFeature", "()Ljava/lang/Boolean;", "barrierType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;", "getBarrierType", "()Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$CertificateBarrierType;", "interestTrigger", "getInterestTrigger", "autoCall", "getAutoCall", "underlyingDescription", "", "getUnderlyingDescription", "()Ljava/lang/String;", "issuerPrice", "", "getIssuerPrice", "participationLevel", "getParticipationLevel", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface CertificateMetaData extends ComplexProductCommon {
        Meta<Float> getAutoCall();

        Meta<Float> getBarrierLevel();

        DetailedInstrumentEntity.CertificateBarrierType getBarrierType();

        Meta<Float> getInterestTrigger();

        Meta<Number> getIssuerPrice();

        Boolean getMemoryFeature();

        Meta<Float> getParticipationLevel();

        String getUnderlyingDescription();
    }

    /* compiled from: GetComplexProductMetaDataUseCase.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0012R\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0012R\u001a\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0012R\u0012\u0010 \u001a\u00020!X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u001a\u0010$\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010\u0012R\u0014\u0010&\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0005R\u0014\u0010(\u001a\u0004\u0018\u00010\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0005R\u0014\u0010*\u001a\u0004\u0018\u00010+X¦\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\u0082\u0001\u0002./¨\u00060À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "", "name", "", "getName", "()Ljava/lang/String;", "description", "getDescription", "isin", "getIsin", "id", "getId", "logoUrl", "getLogoUrl", "issuerDate", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "Ljava/util/Date;", "getIssuerDate", "()Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "tradablePricePerUnit", "Ljava/math/BigDecimal;", "getTradablePricePerUnit", "maturityDate", "getMaturityDate", "reserveByDate", "getReserveByDate", "payoutFrequency", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$DateFrequency;", "getPayoutFrequency", "protectionLevel", "", "getProtectionLevel", "riskLevel", "", "getRiskLevel", "()I", "annualEquivalentCost", "getAnnualEquivalentCost", "keyInvestorInformationDocumentUrl", "getKeyInvestorInformationDocumentUrl", "productBrochureAndTargetMarketUrl", "getProductBrochureAndTargetMarketUrl", "outcome", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "getOutcome", "()Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$BondMetaData;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$CertificateMetaData;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ComplexProductCommon {
        Meta<Float> getAnnualEquivalentCost();

        String getDescription();

        String getId();

        String getIsin();

        Meta<Date> getIssuerDate();

        String getKeyInvestorInformationDocumentUrl();

        String getLogoUrl();

        Meta<Date> getMaturityDate();

        String getName();

        OutcomeType getOutcome();

        Meta<DetailedInstrumentEntity.DateFrequency> getPayoutFrequency();

        String getProductBrochureAndTargetMarketUrl();

        Meta<Float> getProtectionLevel();

        Meta<Date> getReserveByDate();

        int getRiskLevel();

        Meta<BigDecimal> getTradablePricePerUnit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatDate(Date date) {
        return MfStringUtils.INSTANCE.formatDateMedium(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatPercentage(Number number) {
        return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, number, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatAmount(double d) {
        return MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, d, false, false, (String) null, false, 30, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatNumber(BigDecimal bigDecimal) {
        return MfStringUtils.INSTANCE.formatBigDecimalToString(bigDecimal);
    }

    public final ComplexProductCommon invoke(final DetailedInstrumentEntity certificateInstrument) {
        final OutcomeType.PotentialReturnUncapped potentialReturnUncapped;
        Intrinsics.checkNotNullParameter(certificateInstrument, "certificateInstrument");
        final DetailedInstrumentEntity.Detail details = certificateInstrument.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            return new BondMetaData(details, certificateInstrument) { // from class: com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase$invoke$1
                private final GetComplexProductMetaDataUseCase.Meta<Float> annualEquivalentCost;
                private final GetComplexProductMetaDataUseCase.Meta<BigDecimal> annualYield;
                private final DetailedInstrumentEntity.BondDayCountConvention dayCountConvention;
                private final String description;
                private final String id;
                private final DetailedInstrumentEntity.InterestType interestType;
                private final String isin;
                private final String issuerCountry;
                private final GetComplexProductMetaDataUseCase.Meta<Date> issuerDate;
                private final GetComplexProductMetaDataUseCase.Meta<Float> issuerPrice;
                private final String keyInvestorInformationDocumentUrl;
                private final String logoUrl;
                private final GetComplexProductMetaDataUseCase.Meta<Double> lotSize;
                private final GetComplexProductMetaDataUseCase.Meta<Date> maturityDate;
                private final String name;
                private final GetComplexProductMetaDataUseCase.Meta<Double> nominalAmount;
                private final GetComplexProductMetaDataUseCase.OutcomeType outcome;
                private final GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> payoutFrequency;
                private final String productBrochureAndTargetMarketUrl;
                private final GetComplexProductMetaDataUseCase.Meta<Float> protectionLevel;
                private final GetComplexProductMetaDataUseCase.Meta<Float> redemptionPrice;
                private final GetComplexProductMetaDataUseCase.Meta<Date> reserveByDate;
                private final int riskLevel;
                private final GetComplexProductMetaDataUseCase.Meta<Float> structuringCost;
                private final GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom interestRateFrom;
                    GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom interestRateFrom2;
                    String invoke$formatPercentage;
                    String invoke$formatNumber;
                    String invoke$formatDate;
                    String invoke$formatDate2;
                    GetComplexProductMetaDataUseCase.Meta<Date> meta;
                    GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> meta2;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta3;
                    String invoke$formatNumber2;
                    String invoke$formatNumber3;
                    String invoke$formatNumber4;
                    String invoke$formatNumber5;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta4;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta5;
                    BigDecimal mid;
                    String invoke$formatPercentage2;
                    String invoke$formatPercentage3;
                    String invoke$formatPercentage4;
                    String invoke$formatPercentage5;
                    String description;
                    String invoke$formatDate3;
                    GetComplexProductMetaDataUseCase.OutcomeType.InterestRate interestRate;
                    String invoke$formatPercentage6;
                    DetailedInstrumentEntity.Detail.Bond bond = (DetailedInstrumentEntity.Detail.Bond) details;
                    DetailedInstrumentEntity.InterestType interestType = bond.getInterestType();
                    GetComplexProductMetaDataUseCase.Meta<BigDecimal> meta6 = null;
                    Boolean valueOf = interestType != null ? Boolean.valueOf(interestType.isDynamicRate()) : null;
                    if (Intrinsics.areEqual((Object) valueOf, (Object) false)) {
                        Float outcomeInterestRate = bond.getOutcomeInterestRate();
                        if (outcomeInterestRate != null) {
                            invoke$formatPercentage6 = GetComplexProductMetaDataUseCase.invoke$formatPercentage(Float.valueOf(outcomeInterestRate.floatValue()));
                            interestRate = new GetComplexProductMetaDataUseCase.OutcomeType.InterestRate(invoke$formatPercentage6);
                        } else {
                            interestRate = null;
                        }
                        interestRateFrom = interestRate;
                    } else if (Intrinsics.areEqual((Object) valueOf, (Object) true)) {
                        Float outcomeInterestRate2 = bond.getOutcomeInterestRate();
                        if (outcomeInterestRate2 != null) {
                            invoke$formatPercentage = GetComplexProductMetaDataUseCase.invoke$formatPercentage(Float.valueOf(outcomeInterestRate2.floatValue()));
                            interestRateFrom2 = new GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom(invoke$formatPercentage, certificateInstrument.getDescription());
                        } else {
                            interestRateFrom2 = null;
                        }
                        interestRateFrom = interestRateFrom2;
                    } else {
                        if (valueOf != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        interestRateFrom = null;
                    }
                    this.outcome = interestRateFrom;
                    this.name = certificateInstrument.getName();
                    String description2 = certificateInstrument.getDescription();
                    this.description = description2 == null ? "" : description2;
                    this.isin = certificateInstrument.getIsin();
                    this.id = certificateInstrument.getId();
                    DetailedInstrumentEntity.InstrumentPrice price = certificateInstrument.getPrice();
                    BigDecimal valueOf2 = BigDecimal.valueOf(price != null ? price.getCurrent() : 0.0d);
                    Intrinsics.checkNotNull(valueOf2);
                    BigDecimal valueOf3 = BigDecimal.valueOf(100L);
                    Intrinsics.checkNotNullExpressionValue(valueOf3, "valueOf(...)");
                    BigDecimal multiply = valueOf2.multiply(valueOf3);
                    Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
                    invoke$formatNumber = GetComplexProductMetaDataUseCase.invoke$formatNumber(multiply);
                    this.tradablePricePerUnit = new GetComplexProductMetaDataUseCase.Meta<>(valueOf2, invoke$formatNumber);
                    this.logoUrl = certificateInstrument.getLogo();
                    Date date = new Date(bond.getIssuanceDate());
                    invoke$formatDate = GetComplexProductMetaDataUseCase.invoke$formatDate(new Date(bond.getIssuanceDate()));
                    String str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    this.issuerDate = new GetComplexProductMetaDataUseCase.Meta<>(date, invoke$formatDate == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : invoke$formatDate);
                    Date date2 = new Date(bond.getMaturityDate());
                    invoke$formatDate2 = GetComplexProductMetaDataUseCase.invoke$formatDate(new Date(bond.getMaturityDate()));
                    this.maturityDate = new GetComplexProductMetaDataUseCase.Meta<>(date2, invoke$formatDate2 == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : invoke$formatDate2);
                    Long reserveByDate = bond.getReserveByDate();
                    if (reserveByDate != null) {
                        long longValue = reserveByDate.longValue();
                        Date date3 = new Date(longValue);
                        invoke$formatDate3 = GetComplexProductMetaDataUseCase.invoke$formatDate(new Date(longValue));
                        meta = new GetComplexProductMetaDataUseCase.Meta<>(date3, invoke$formatDate3 != null ? invoke$formatDate3 : str);
                    } else {
                        meta = null;
                    }
                    this.reserveByDate = meta;
                    if (bond.getInterestType() != DetailedInstrumentEntity.InterestType.ZeroCoupon) {
                        if (bond.getCouponType() == DetailedInstrumentEntity.CouponType.ONE_OFF_COUPON) {
                            description = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14080getInstrumentPayoutFrequencyOneOffJxLJQgU(), new MfSParam[0]);
                        } else {
                            description = InstrumentUtils.INSTANCE.toDescription(bond.getPayoutFrequency());
                        }
                        meta2 = new GetComplexProductMetaDataUseCase.Meta<>(bond.getPayoutFrequency(), description);
                    } else {
                        meta2 = null;
                    }
                    this.payoutFrequency = meta2;
                    Float protection = bond.getProtection();
                    if (protection != null) {
                        float floatValue = protection.floatValue();
                        Float valueOf4 = Float.valueOf(floatValue);
                        invoke$formatPercentage5 = GetComplexProductMetaDataUseCase.invoke$formatPercentage(Float.valueOf(floatValue));
                        meta3 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf4, invoke$formatPercentage5);
                    } else {
                        meta3 = null;
                    }
                    this.protectionLevel = meta3;
                    Float valueOf5 = Float.valueOf(bond.getIssuePrice());
                    BigDecimal multiply2 = new BigDecimal(String.valueOf(bond.getIssuePrice())).multiply(new BigDecimal(100));
                    Intrinsics.checkNotNullExpressionValue(multiply2, "multiply(...)");
                    invoke$formatNumber2 = GetComplexProductMetaDataUseCase.invoke$formatNumber(multiply2);
                    this.issuerPrice = new GetComplexProductMetaDataUseCase.Meta<>(valueOf5, invoke$formatNumber2);
                    this.issuerCountry = bond.getIssuerCountry();
                    Float valueOf6 = Float.valueOf(bond.getRedemptionPrice());
                    BigDecimal multiply3 = new BigDecimal(String.valueOf(bond.getRedemptionPrice())).multiply(new BigDecimal(100));
                    Intrinsics.checkNotNullExpressionValue(multiply3, "multiply(...)");
                    invoke$formatNumber3 = GetComplexProductMetaDataUseCase.invoke$formatNumber(multiply3);
                    this.redemptionPrice = new GetComplexProductMetaDataUseCase.Meta<>(valueOf6, invoke$formatNumber3);
                    Double valueOf7 = Double.valueOf(bond.getNominalAmount());
                    BigDecimal valueOf8 = BigDecimal.valueOf(bond.getNominalAmount());
                    Intrinsics.checkNotNullExpressionValue(valueOf8, "valueOf(...)");
                    invoke$formatNumber4 = GetComplexProductMetaDataUseCase.invoke$formatNumber(valueOf8);
                    this.nominalAmount = new GetComplexProductMetaDataUseCase.Meta<>(valueOf7, invoke$formatNumber4);
                    Double valueOf9 = Double.valueOf(bond.getNominalAmount());
                    BigDecimal valueOf10 = BigDecimal.valueOf(bond.getNominalAmount());
                    Intrinsics.checkNotNullExpressionValue(valueOf10, "valueOf(...)");
                    invoke$formatNumber5 = GetComplexProductMetaDataUseCase.invoke$formatNumber(valueOf10);
                    this.lotSize = new GetComplexProductMetaDataUseCase.Meta<>(valueOf9, invoke$formatNumber5);
                    this.riskLevel = bond.getRiskLevel();
                    Float annualEquivalentCost = bond.getAnnualEquivalentCost();
                    if (annualEquivalentCost != null) {
                        float floatValue2 = annualEquivalentCost.floatValue();
                        Float valueOf11 = Float.valueOf(floatValue2);
                        invoke$formatPercentage4 = GetComplexProductMetaDataUseCase.invoke$formatPercentage(Float.valueOf(floatValue2));
                        meta4 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf11, invoke$formatPercentage4);
                    } else {
                        meta4 = null;
                    }
                    this.annualEquivalentCost = meta4;
                    Float structuringCost = bond.getStructuringCost();
                    if (structuringCost != null) {
                        float floatValue3 = structuringCost.floatValue();
                        Float valueOf12 = Float.valueOf(floatValue3);
                        invoke$formatPercentage3 = GetComplexProductMetaDataUseCase.invoke$formatPercentage(Float.valueOf(floatValue3));
                        meta5 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf12, invoke$formatPercentage3);
                    } else {
                        meta5 = null;
                    }
                    this.structuringCost = meta5;
                    this.keyInvestorInformationDocumentUrl = bond.getKeyInvestorInformationDocumentUrl();
                    this.productBrochureAndTargetMarketUrl = bond.getProductBrochureAndTargetMarketUrl();
                    this.dayCountConvention = bond.getDayCountConvention();
                    this.interestType = bond.getInterestType();
                    DetailedInstrumentEntity.Detail.Bond.Yield yield = bond.getYield();
                    if (yield != null && (mid = yield.getMid()) != null) {
                        invoke$formatPercentage2 = GetComplexProductMetaDataUseCase.invoke$formatPercentage(mid);
                        meta6 = new GetComplexProductMetaDataUseCase.Meta<>(mid, invoke$formatPercentage2);
                    }
                    this.annualYield = meta6;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.OutcomeType getOutcome() {
                    return this.outcome;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getName() {
                    return this.name;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getDescription() {
                    return this.description;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getIsin() {
                    return this.isin;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getId() {
                    return this.id;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<BigDecimal> getTradablePricePerUnit() {
                    return this.tradablePricePerUnit;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getLogoUrl() {
                    return this.logoUrl;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getIssuerDate() {
                    return this.issuerDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getMaturityDate() {
                    return this.maturityDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getReserveByDate() {
                    return this.reserveByDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> getPayoutFrequency() {
                    return this.payoutFrequency;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Float> getProtectionLevel() {
                    return this.protectionLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getIssuerPrice() {
                    return this.issuerPrice;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public String getIssuerCountry() {
                    return this.issuerCountry;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getRedemptionPrice() {
                    return this.redemptionPrice;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<Double> getNominalAmount() {
                    return this.nominalAmount;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<Double> getLotSize() {
                    return this.lotSize;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public int getRiskLevel() {
                    return this.riskLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Float> getAnnualEquivalentCost() {
                    return this.annualEquivalentCost;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getStructuringCost() {
                    return this.structuringCost;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getKeyInvestorInformationDocumentUrl() {
                    return this.keyInvestorInformationDocumentUrl;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getProductBrochureAndTargetMarketUrl() {
                    return this.productBrochureAndTargetMarketUrl;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public DetailedInstrumentEntity.BondDayCountConvention getDayCountConvention() {
                    return this.dayCountConvention;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public DetailedInstrumentEntity.InterestType getInterestType() {
                    return this.interestType;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.BondMetaData
                public GetComplexProductMetaDataUseCase.Meta<BigDecimal> getAnnualYield() {
                    return this.annualYield;
                }
            };
        }
        if (details instanceof DetailedInstrumentEntity.Detail.Certificate) {
            DetailedInstrumentEntity.Detail.Certificate certificate = (DetailedInstrumentEntity.Detail.Certificate) details;
            Float maxInterest = certificate.getOutcome().getMaxInterest();
            Float minInterest = certificate.getOutcome().getMinInterest();
            Float maxCap = certificate.getOutcome().getMaxCap();
            if (maxCap != null) {
                if (maxInterest != null && minInterest != null && Intrinsics.areEqual(maxCap, maxInterest) && Intrinsics.areEqual(maxCap, minInterest)) {
                    potentialReturnUncapped = new OutcomeType.InterestRate(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(maxInterest.floatValue()), false, 2, null));
                } else {
                    potentialReturnUncapped = new OutcomeType.PotentialReturnCapped(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(maxCap.floatValue()), false, 2, null));
                }
            } else if (maxInterest != null) {
                if (minInterest != null && Intrinsics.areEqual(maxInterest, minInterest)) {
                    potentialReturnUncapped = new OutcomeType.InterestRate(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(minInterest.floatValue()), false, 2, null));
                } else {
                    potentialReturnUncapped = new OutcomeType.PotentialCoupon(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(maxInterest.floatValue()), false, 2, null));
                }
            } else if (minInterest != null) {
                potentialReturnUncapped = new OutcomeType.InterestRateFrom(MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(minInterest.floatValue()), false, 2, null), certificateInstrument.getDescription());
            } else {
                potentialReturnUncapped = OutcomeType.PotentialReturnUncapped.INSTANCE;
            }
            return new CertificateMetaData(potentialReturnUncapped, certificateInstrument, details) { // from class: com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase$invoke$2
                private final GetComplexProductMetaDataUseCase.Meta<Float> annualEquivalentCost;
                private final GetComplexProductMetaDataUseCase.Meta<Float> autoCall;
                private final GetComplexProductMetaDataUseCase.Meta<Float> barrierLevel;
                private final DetailedInstrumentEntity.CertificateBarrierType barrierType;
                private final String description;
                private final String id;
                private final GetComplexProductMetaDataUseCase.Meta<Float> interestTrigger;
                private final String isin;
                private final GetComplexProductMetaDataUseCase.Meta<Date> issuerDate;
                private final GetComplexProductMetaDataUseCase.Meta<Number> issuerPrice;
                private final String keyInvestorInformationDocumentUrl;
                private final String logoUrl;
                private final GetComplexProductMetaDataUseCase.Meta<Date> maturityDate;
                private final Boolean memoryFeature;
                private final String name;
                private final GetComplexProductMetaDataUseCase.OutcomeType outcome;
                private final GetComplexProductMetaDataUseCase.Meta<Float> participationLevel;
                private final GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> payoutFrequency;
                private final String productBrochureAndTargetMarketUrl;
                private final GetComplexProductMetaDataUseCase.Meta<Float> protectionLevel;
                private final GetComplexProductMetaDataUseCase.Meta<Date> reserveByDate;
                private final int riskLevel;
                private final GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit;
                private final String underlyingDescription;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    GetComplexProductMetaDataUseCase.Meta<BigDecimal> meta;
                    String invoke$formatDate$0;
                    String invoke$formatDate$02;
                    GetComplexProductMetaDataUseCase.Meta<Date> meta2;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta3;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta4;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta5;
                    GetComplexProductMetaDataUseCase.Meta<Float> meta6;
                    String invoke$formatPercentage$1;
                    GetComplexProductMetaDataUseCase.Meta<Number> meta7;
                    String invoke$formatPercentage$12;
                    String invoke$formatPercentage$13;
                    String invoke$formatPercentage$14;
                    String invoke$formatPercentage$15;
                    String invoke$formatPercentage$16;
                    String invoke$formatDate$03;
                    BigDecimal valueOf;
                    String invoke$formatAmount;
                    this.outcome = potentialReturnUncapped;
                    this.name = certificateInstrument.getName();
                    String description = certificateInstrument.getDescription();
                    this.description = description == null ? "" : description;
                    this.isin = certificateInstrument.getIsin();
                    this.id = certificateInstrument.getId();
                    DetailedInstrumentEntity.InstrumentPrice price = certificateInstrument.getPrice();
                    GetComplexProductMetaDataUseCase.Meta<Float> meta8 = null;
                    if (price == null || (valueOf = BigDecimal.valueOf(price.getCurrent())) == null) {
                        meta = null;
                    } else {
                        invoke$formatAmount = GetComplexProductMetaDataUseCase.invoke$formatAmount(valueOf.doubleValue());
                        meta = new GetComplexProductMetaDataUseCase.Meta<>(valueOf, invoke$formatAmount);
                    }
                    this.tradablePricePerUnit = meta;
                    this.logoUrl = certificateInstrument.getLogo();
                    DetailedInstrumentEntity.Detail.Certificate certificate2 = (DetailedInstrumentEntity.Detail.Certificate) details;
                    Date date = new Date(certificate2.getIssuanceDate());
                    invoke$formatDate$0 = GetComplexProductMetaDataUseCase.invoke$formatDate$0(new Date(certificate2.getIssuanceDate()));
                    String str = InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER;
                    this.issuerDate = new GetComplexProductMetaDataUseCase.Meta<>(date, invoke$formatDate$0 == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : invoke$formatDate$0);
                    Date date2 = new Date(certificate2.getMaturityDate());
                    invoke$formatDate$02 = GetComplexProductMetaDataUseCase.invoke$formatDate$0(new Date(certificate2.getMaturityDate()));
                    this.maturityDate = new GetComplexProductMetaDataUseCase.Meta<>(date2, invoke$formatDate$02 == null ? InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER : invoke$formatDate$02);
                    Long reserveByDate = certificate2.getReserveByDate();
                    if (reserveByDate != null) {
                        long longValue = reserveByDate.longValue();
                        Date date3 = new Date(longValue);
                        invoke$formatDate$03 = GetComplexProductMetaDataUseCase.invoke$formatDate$0(new Date(longValue));
                        meta2 = new GetComplexProductMetaDataUseCase.Meta<>(date3, invoke$formatDate$03 != null ? invoke$formatDate$03 : str);
                    } else {
                        meta2 = null;
                    }
                    this.reserveByDate = meta2;
                    DetailedInstrumentEntity.DateFrequency payoutFrequency = certificate2.getPayoutFrequency();
                    this.payoutFrequency = new GetComplexProductMetaDataUseCase.Meta<>(payoutFrequency, InstrumentUtils.INSTANCE.toDescription(payoutFrequency));
                    Float participationLevel = certificate2.getParticipationLevel();
                    if (participationLevel != null) {
                        float floatValue = participationLevel.floatValue();
                        Float valueOf2 = Float.valueOf(floatValue);
                        invoke$formatPercentage$16 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(floatValue);
                        meta3 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf2, invoke$formatPercentage$16);
                    } else {
                        meta3 = null;
                    }
                    this.participationLevel = meta3;
                    Float autoCall = certificate2.getAutoCall();
                    if (autoCall != null) {
                        float floatValue2 = autoCall.floatValue();
                        Float valueOf3 = Float.valueOf(floatValue2);
                        invoke$formatPercentage$15 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(floatValue2);
                        meta4 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf3, invoke$formatPercentage$15);
                    } else {
                        meta4 = null;
                    }
                    this.autoCall = meta4;
                    Float interestTrigger = certificate2.getInterestTrigger();
                    if (interestTrigger != null) {
                        float floatValue3 = interestTrigger.floatValue();
                        Float valueOf4 = Float.valueOf(floatValue3);
                        invoke$formatPercentage$14 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(floatValue3);
                        meta5 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf4, invoke$formatPercentage$14);
                    } else {
                        meta5 = null;
                    }
                    this.interestTrigger = meta5;
                    Float protection = certificate2.getProtection();
                    if (protection != null) {
                        float floatValue4 = protection.floatValue();
                        Float valueOf5 = Float.valueOf(floatValue4);
                        invoke$formatPercentage$13 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(floatValue4);
                        meta6 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf5, invoke$formatPercentage$13);
                    } else {
                        meta6 = null;
                    }
                    this.protectionLevel = meta6;
                    float barrier = certificate2.getBarrier();
                    Float valueOf6 = Float.valueOf(barrier);
                    invoke$formatPercentage$1 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(barrier);
                    this.barrierLevel = new GetComplexProductMetaDataUseCase.Meta<>(valueOf6, invoke$formatPercentage$1);
                    this.memoryFeature = certificate2.getMemoryFeature();
                    this.barrierType = certificate2.getBarrierType();
                    DetailedInstrumentEntity.InstrumentPrice price2 = certificateInstrument.getPrice();
                    if (price2 != null) {
                        double current = price2.getCurrent();
                        meta7 = new GetComplexProductMetaDataUseCase.Meta<>(Double.valueOf(current), MfStringUtils.formatAmount$default(MfStringUtils.INSTANCE, current, false, false, (String) null, false, 30, (Object) null));
                    } else {
                        meta7 = null;
                    }
                    this.issuerPrice = meta7;
                    this.riskLevel = certificate2.getRiskLevel();
                    this.underlyingDescription = certificate2.getUnderlyingDescription();
                    Float annualEquivalentCost = certificate2.getAnnualEquivalentCost();
                    if (annualEquivalentCost != null) {
                        float floatValue5 = annualEquivalentCost.floatValue();
                        Float valueOf7 = Float.valueOf(floatValue5);
                        invoke$formatPercentage$12 = GetComplexProductMetaDataUseCase.invoke$formatPercentage$1(floatValue5);
                        meta8 = new GetComplexProductMetaDataUseCase.Meta<>(valueOf7, invoke$formatPercentage$12);
                    }
                    this.annualEquivalentCost = meta8;
                    this.keyInvestorInformationDocumentUrl = certificate2.getKeyInvestorInformationDocumentUrl();
                    this.productBrochureAndTargetMarketUrl = certificate2.getProductBrochureAndTargetMarketUrl();
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.OutcomeType getOutcome() {
                    return this.outcome;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getName() {
                    return this.name;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getDescription() {
                    return this.description;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getIsin() {
                    return this.isin;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getId() {
                    return this.id;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<BigDecimal> getTradablePricePerUnit() {
                    return this.tradablePricePerUnit;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getLogoUrl() {
                    return this.logoUrl;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getIssuerDate() {
                    return this.issuerDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getMaturityDate() {
                    return this.maturityDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Date> getReserveByDate() {
                    return this.reserveByDate;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> getPayoutFrequency() {
                    return this.payoutFrequency;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getParticipationLevel() {
                    return this.participationLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getAutoCall() {
                    return this.autoCall;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getInterestTrigger() {
                    return this.interestTrigger;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Float> getProtectionLevel() {
                    return this.protectionLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public GetComplexProductMetaDataUseCase.Meta<Float> getBarrierLevel() {
                    return this.barrierLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public Boolean getMemoryFeature() {
                    return this.memoryFeature;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public DetailedInstrumentEntity.CertificateBarrierType getBarrierType() {
                    return this.barrierType;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public GetComplexProductMetaDataUseCase.Meta<Number> getIssuerPrice() {
                    return this.issuerPrice;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public int getRiskLevel() {
                    return this.riskLevel;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.CertificateMetaData
                public String getUnderlyingDescription() {
                    return this.underlyingDescription;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public GetComplexProductMetaDataUseCase.Meta<Float> getAnnualEquivalentCost() {
                    return this.annualEquivalentCost;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getKeyInvestorInformationDocumentUrl() {
                    return this.keyInvestorInformationDocumentUrl;
                }

                @Override // com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase.ComplexProductCommon
                public String getProductBrochureAndTargetMarketUrl() {
                    return this.productBrochureAndTargetMarketUrl;
                }
            };
        }
        if (!(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !(details instanceof DetailedInstrumentEntity.Detail.Unknown)) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalArgumentException("This function accepts only Certificate or Bonds");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatDate$0(Date date) {
        return MfStringUtils.INSTANCE.formatDateMedium(date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String invoke$formatPercentage$1(float f) {
        return MfStringUtils.formatPercentage$default(MfStringUtils.INSTANCE, Double.valueOf(f), false, 2, null);
    }

    /* compiled from: GetComplexProductMetaDataUseCase.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0000HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0003\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", ExifInterface.GPS_DIRECTION_TRUE, "", "raw", Message.JsonKeys.FORMATTED, "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getRaw", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getFormatted", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$Meta;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Meta<T> {
        public static final int $stable = 0;
        private final String formatted;
        private final T raw;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Meta copy$default(Meta meta, Object obj, String str, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = meta.raw;
            }
            if ((i & 2) != 0) {
                str = meta.formatted;
            }
            return meta.copy(obj, str);
        }

        public final T component1() {
            return this.raw;
        }

        /* renamed from: component2, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public final Meta<T> copy(T raw, String formatted) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            return new Meta<>(raw, formatted);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Meta)) {
                return false;
            }
            Meta meta = (Meta) other;
            return Intrinsics.areEqual(this.raw, meta.raw) && Intrinsics.areEqual(this.formatted, meta.formatted);
        }

        public int hashCode() {
            return (this.raw.hashCode() * 31) + this.formatted.hashCode();
        }

        public String toString() {
            return "Meta(raw=" + this.raw + ", formatted=" + this.formatted + ")";
        }

        public Meta(T raw, String formatted) {
            Intrinsics.checkNotNullParameter(raw, "raw");
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.raw = raw;
            this.formatted = formatted;
        }

        public final String getFormatted() {
            return this.formatted;
        }

        public final T getRaw() {
            return this.raw;
        }
    }

    /* compiled from: GetComplexProductMetaDataUseCase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0005\u0002\u0003\u0004\u0005\u0006\u0082\u0001\u0005\u0007\b\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "", "PotentialReturnUncapped", "InterestRate", "InterestRateFrom", "PotentialCoupon", "PotentialReturnCapped", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$InterestRate;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$InterestRateFrom;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialCoupon;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialReturnCapped;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialReturnUncapped;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface OutcomeType {

        /* compiled from: GetComplexProductMetaDataUseCase.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialReturnUncapped;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PotentialReturnUncapped implements OutcomeType {
            public static final int $stable = 0;
            public static final PotentialReturnUncapped INSTANCE = new PotentialReturnUncapped();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof PotentialReturnUncapped)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return -46584812;
            }

            public String toString() {
                return "PotentialReturnUncapped";
            }

            private PotentialReturnUncapped() {
            }
        }

        /* compiled from: GetComplexProductMetaDataUseCase.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$InterestRate;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "formattedPercentage", "", "<init>", "(Ljava/lang/String;)V", "getFormattedPercentage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InterestRate implements OutcomeType {
            public static final int $stable = 0;
            private final String formattedPercentage;

            public static /* synthetic */ InterestRate copy$default(InterestRate interestRate, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = interestRate.formattedPercentage;
                }
                return interestRate.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }

            public final InterestRate copy(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                return new InterestRate(formattedPercentage);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof InterestRate) && Intrinsics.areEqual(this.formattedPercentage, ((InterestRate) other).formattedPercentage);
            }

            public int hashCode() {
                return this.formattedPercentage.hashCode();
            }

            public String toString() {
                return "InterestRate(formattedPercentage=" + this.formattedPercentage + ")";
            }

            public InterestRate(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                this.formattedPercentage = formattedPercentage;
            }

            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }
        }

        /* compiled from: GetComplexProductMetaDataUseCase.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$InterestRateFrom;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "formattedPercentage", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFormattedPercentage", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class InterestRateFrom implements OutcomeType {
            public static final int $stable = 0;
            private final String description;
            private final String formattedPercentage;

            public static /* synthetic */ InterestRateFrom copy$default(InterestRateFrom interestRateFrom, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = interestRateFrom.formattedPercentage;
                }
                if ((i & 2) != 0) {
                    str2 = interestRateFrom.description;
                }
                return interestRateFrom.copy(str, str2);
            }

            /* renamed from: component1, reason: from getter */
            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final InterestRateFrom copy(String formattedPercentage, String description) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                return new InterestRateFrom(formattedPercentage, description);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof InterestRateFrom)) {
                    return false;
                }
                InterestRateFrom interestRateFrom = (InterestRateFrom) other;
                return Intrinsics.areEqual(this.formattedPercentage, interestRateFrom.formattedPercentage) && Intrinsics.areEqual(this.description, interestRateFrom.description);
            }

            public int hashCode() {
                int hashCode = this.formattedPercentage.hashCode() * 31;
                String str = this.description;
                return hashCode + (str == null ? 0 : str.hashCode());
            }

            public String toString() {
                return "InterestRateFrom(formattedPercentage=" + this.formattedPercentage + ", description=" + this.description + ")";
            }

            public InterestRateFrom(String formattedPercentage, String str) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                this.formattedPercentage = formattedPercentage;
                this.description = str;
            }

            public final String getDescription() {
                return this.description;
            }

            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }
        }

        /* compiled from: GetComplexProductMetaDataUseCase.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialCoupon;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "formattedPercentage", "", "<init>", "(Ljava/lang/String;)V", "getFormattedPercentage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PotentialCoupon implements OutcomeType {
            public static final int $stable = 0;
            private final String formattedPercentage;

            public static /* synthetic */ PotentialCoupon copy$default(PotentialCoupon potentialCoupon, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = potentialCoupon.formattedPercentage;
                }
                return potentialCoupon.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }

            public final PotentialCoupon copy(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                return new PotentialCoupon(formattedPercentage);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PotentialCoupon) && Intrinsics.areEqual(this.formattedPercentage, ((PotentialCoupon) other).formattedPercentage);
            }

            public int hashCode() {
                return this.formattedPercentage.hashCode();
            }

            public String toString() {
                return "PotentialCoupon(formattedPercentage=" + this.formattedPercentage + ")";
            }

            public PotentialCoupon(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                this.formattedPercentage = formattedPercentage;
            }

            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }
        }

        /* compiled from: GetComplexProductMetaDataUseCase.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType$PotentialReturnCapped;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "formattedPercentage", "", "<init>", "(Ljava/lang/String;)V", "getFormattedPercentage", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class PotentialReturnCapped implements OutcomeType {
            public static final int $stable = 0;
            private final String formattedPercentage;

            public static /* synthetic */ PotentialReturnCapped copy$default(PotentialReturnCapped potentialReturnCapped, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = potentialReturnCapped.formattedPercentage;
                }
                return potentialReturnCapped.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }

            public final PotentialReturnCapped copy(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                return new PotentialReturnCapped(formattedPercentage);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PotentialReturnCapped) && Intrinsics.areEqual(this.formattedPercentage, ((PotentialReturnCapped) other).formattedPercentage);
            }

            public int hashCode() {
                return this.formattedPercentage.hashCode();
            }

            public String toString() {
                return "PotentialReturnCapped(formattedPercentage=" + this.formattedPercentage + ")";
            }

            public PotentialReturnCapped(String formattedPercentage) {
                Intrinsics.checkNotNullParameter(formattedPercentage, "formattedPercentage");
                this.formattedPercentage = formattedPercentage;
            }

            public final String getFormattedPercentage() {
                return this.formattedPercentage;
            }
        }
    }
}
