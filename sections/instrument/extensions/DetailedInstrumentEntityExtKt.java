package com.moneyfarm.sections.instrument.extensions;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetailedInstrumentEntityExt.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\tH\u0000\u001a\f\u0010\n\u001a\u00020\u000b*\u00020\u0002H\u0000\u001a\f\u0010\f\u001a\u00020\u000b*\u00020\u0002H\u0000\"!\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\r"}, d2 = {"EXCHANGES_WITH_DEDICATED_PRICE_SOURCE", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "getEXCHANGES_WITH_DEDICATED_PRICE_SOURCE", "()[Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$ExchangeSource;", "EXCHANGES_WITH_DEDICATED_PRICE_SOURCE$delegate", "Lkotlin/Lazy;", "isComplexProduct", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "toXoPriceSourceLabel", "", "toDescription", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DetailedInstrumentEntityExtKt {
    private static final Lazy EXCHANGES_WITH_DEDICATED_PRICE_SOURCE$delegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.extensions.DetailedInstrumentEntityExtKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            DetailedInstrumentEntity.ExchangeSource[] EXCHANGES_WITH_DEDICATED_PRICE_SOURCE_delegate$lambda$0;
            EXCHANGES_WITH_DEDICATED_PRICE_SOURCE_delegate$lambda$0 = DetailedInstrumentEntityExtKt.EXCHANGES_WITH_DEDICATED_PRICE_SOURCE_delegate$lambda$0();
            return EXCHANGES_WITH_DEDICATED_PRICE_SOURCE_delegate$lambda$0;
        }
    });

    /* compiled from: DetailedInstrumentEntityExt.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.ExchangeSource.values().length];
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.CBOE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.ETLX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.MOTX.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.MTAA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.TREU.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XAMS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XBRU.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XETR.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XLON.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMAD.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMSM.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XMTU.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XOFF.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XPAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XNAS.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.XNYS.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[DetailedInstrumentEntity.ExchangeSource.UNKNOWN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final DetailedInstrumentEntity.ExchangeSource[] getEXCHANGES_WITH_DEDICATED_PRICE_SOURCE() {
        return (DetailedInstrumentEntity.ExchangeSource[]) EXCHANGES_WITH_DEDICATED_PRICE_SOURCE$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DetailedInstrumentEntity.ExchangeSource[] EXCHANGES_WITH_DEDICATED_PRICE_SOURCE_delegate$lambda$0() {
        return new DetailedInstrumentEntity.ExchangeSource[]{DetailedInstrumentEntity.ExchangeSource.ETLX, DetailedInstrumentEntity.ExchangeSource.MOTX, DetailedInstrumentEntity.ExchangeSource.MTAA, DetailedInstrumentEntity.ExchangeSource.XLON, DetailedInstrumentEntity.ExchangeSource.TREU};
    }

    public static final boolean isComplexProduct(DetailedInstrumentEntity detailedInstrumentEntity) {
        Intrinsics.checkNotNullParameter(detailedInstrumentEntity, "<this>");
        return CollectionsKt.listOf((Object[]) new AssetTypeEntity[]{AssetTypeEntity.CERTIFICATE, AssetTypeEntity.BOND}).contains(detailedInstrumentEntity.getAssetType());
    }

    public static final String toXoPriceSourceLabel(DetailedInstrumentEntity.ExchangeSource exchangeSource) {
        Intrinsics.checkNotNullParameter(exchangeSource, "<this>");
        if (!ArraysKt.contains(getEXCHANGES_WITH_DEDICATED_PRICE_SOURCE(), exchangeSource)) {
            exchangeSource = DetailedInstrumentEntity.ExchangeSource.CBOE;
        }
        return toDescription(exchangeSource);
    }

    public static final String toDescription(DetailedInstrumentEntity.ExchangeSource exchangeSource) {
        Intrinsics.checkNotNullParameter(exchangeSource, "<this>");
        switch (WhenMappings.$EnumSwitchMapping$0[exchangeSource.ordinal()]) {
            case 1:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13660getExchangeCBOENameJxLJQgU(), new MfSParam[0]);
            case 2:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13661getExchangeETLXNameJxLJQgU(), new MfSParam[0]);
            case 3:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13662getExchangeMOTXNameJxLJQgU(), new MfSParam[0]);
            case 4:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13663getExchangeMTAANameJxLJQgU(), new MfSParam[0]);
            case 5:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13664getExchangeTREUNameJxLJQgU(), new MfSParam[0]);
            case 6:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13665getExchangeXAMSNameJxLJQgU(), new MfSParam[0]);
            case 7:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13666getExchangeXBRUNameJxLJQgU(), new MfSParam[0]);
            case 8:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13667getExchangeXETRNameJxLJQgU(), new MfSParam[0]);
            case 9:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13668getExchangeXLONNameJxLJQgU(), new MfSParam[0]);
            case 10:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13669getExchangeXMADNameJxLJQgU(), new MfSParam[0]);
            case 11:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13670getExchangeXMSMNameJxLJQgU(), new MfSParam[0]);
            case 12:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13671getExchangeXMTUNameJxLJQgU(), new MfSParam[0]);
            case 13:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13674getExchangeXOFFNameJxLJQgU(), new MfSParam[0]);
            case 14:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13675getExchangeXPARNameJxLJQgU(), new MfSParam[0]);
            case 15:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13672getExchangeXNASNameJxLJQgU(), new MfSParam[0]);
            case 16:
                return MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13673getExchangeXNYSNameJxLJQgU(), new MfSParam[0]);
            case 17:
                return "";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
