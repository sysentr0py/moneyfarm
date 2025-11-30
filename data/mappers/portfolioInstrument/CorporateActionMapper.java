package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.instruments.CorporateAction;
import com.moneyfarm.data.publicApi.instruments.CorporateActionDecisionStatus;
import com.moneyfarm.data.publicApi.instruments.CorporateActionEventType;
import com.moneyfarm.data.publicApi.instruments.CorporateActionType;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import defpackage.read;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionMapper.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00112\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0011B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "corporateActionStatusMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionStatusMapper;", "corporateActionDecisionStatusMapper", "Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionDecisionStatusMapper;", "<init>", "(Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionStatusMapper;Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionDecisionStatusMapper;)V", "mapFrom", "from", "mapEvent", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event;", "mapTo", "", TypedValues.TransitionType.S_TO, "Companion", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionMapper implements Mapper<CorporateAction, CorporateActionEntity> {
    private static final Companion Companion = new Companion(null);
    private final CorporateActionDecisionStatusMapper corporateActionDecisionStatusMapper;
    private final CorporateActionStatusMapper corporateActionStatusMapper;

    /* compiled from: CorporateActionMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CorporateActionType.values().length];
            try {
                iArr[CorporateActionType.Mandatory.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionType.Voluntary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CorporateActionEventType.values().length];
            try {
                iArr2[CorporateActionEventType.Maturity.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CorporateActionEventType.PartialMaturity.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CorporateActionEventType.EarlyMaturity.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CorporateActionEventType.CallOnIntermediateSecurity.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CorporateActionEventType.Consent.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CorporateActionEventType.Disclosure.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[CorporateActionEventType.DividendReinvestment.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[CorporateActionEventType.RepurchaseOffer.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[CorporateActionEventType.DividendOption.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[CorporateActionEventType.Conversion.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[CorporateActionEventType.Exchange.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[CorporateActionEventType.ExtraOrdinaryGeneralMeeting.ordinal()] = 12;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[CorporateActionEventType.WarrantExercise.ordinal()] = 13;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[CorporateActionEventType.AnnualGeneralMeeting.ordinal()] = 14;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[CorporateActionEventType.OrdinaryGeneralMeeting.ordinal()] = 15;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[CorporateActionEventType.TenderOffer.ordinal()] = 16;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[CorporateActionEventType.IntermediateSecurityDistribution.ordinal()] = 17;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[CorporateActionEventType.StockSplit.ordinal()] = 18;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[CorporateActionEventType.ReverseStockSplit.ordinal()] = 19;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[CorporateActionEventType.Merger.ordinal()] = 20;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[CorporateActionEventType.CapitalIncrease.ordinal()] = 21;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[CorporateActionEventType.Delisting.ordinal()] = 22;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[CorporateActionEventType.BonusIssue.ordinal()] = 23;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public CorporateActionMapper(CorporateActionStatusMapper corporateActionStatusMapper, CorporateActionDecisionStatusMapper corporateActionDecisionStatusMapper) {
        Intrinsics.checkNotNullParameter(corporateActionStatusMapper, "corporateActionStatusMapper");
        Intrinsics.checkNotNullParameter(corporateActionDecisionStatusMapper, "corporateActionDecisionStatusMapper");
        this.corporateActionStatusMapper = corporateActionStatusMapper;
        this.corporateActionDecisionStatusMapper = corporateActionDecisionStatusMapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionEntity mapFrom(CorporateAction from) {
        CorporateActionEntity.Type type;
        Intrinsics.checkNotNullParameter(from, "from");
        CorporateActionEntity.Event mapEvent = mapEvent(from);
        String id = from.getId();
        String instrumentId = from.getInstrumentId();
        CorporateActionEntity.Status mapFrom = this.corporateActionStatusMapper.mapFrom(from.getStatus());
        int i = WhenMappings.$EnumSwitchMapping$0[from.getCorporateActionType().ordinal()];
        if (i == 1) {
            type = CorporateActionEntity.Type.Mandatory;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            type = CorporateActionEntity.Type.Voluntary;
        }
        CorporateActionDecisionStatus decisionStatus = from.getDecisionStatus();
        String str = null;
        CorporateActionEntity.DecisionStatus mapFrom2 = decisionStatus != null ? this.corporateActionDecisionStatusMapper.mapFrom(decisionStatus) : null;
        Date parseDate = read.parseDate(from.getExDate());
        int i2 = WhenMappings.$EnumSwitchMapping$0[from.getCorporateActionType().ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            str = "https://api.moneyfarm.com/v1/corporate-actions/" + from.getId() + "/narrative/file";
        }
        return new CorporateActionEntity(mapEvent, id, instrumentId, mapFrom, type, mapFrom2, parseDate, str);
    }

    private final CorporateActionEntity.Event mapEvent(CorporateAction from) {
        CorporateActionEntity.Event.Maturity maturity;
        CorporateActionEventType eventType = from.getEventType();
        switch (eventType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[eventType.ordinal()]) {
            case -1:
                maturity = null;
                break;
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
                maturity = Companion.buildMaturityEvent(from, CorporateActionEntity.Event.Maturity.Type.Final);
                break;
            case 2:
                maturity = Companion.buildMaturityEvent(from, CorporateActionEntity.Event.Maturity.Type.Partial);
                break;
            case 3:
                maturity = Companion.buildMaturityEvent(from, CorporateActionEntity.Event.Maturity.Type.Early);
                break;
            case 4:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.CallOnIntermediateSecurity);
                break;
            case 5:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Consent);
                break;
            case 6:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Disclosure);
                break;
            case 7:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.DividendReinvestment);
                break;
            case 8:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.RepurchaseOffer);
                break;
            case 9:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.DividendOption);
                break;
            case 10:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Conversion);
                break;
            case 11:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Exchange);
                break;
            case 12:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.ExtraOrdinaryGeneralMeeting);
                break;
            case 13:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.WarrantExercise);
                break;
            case 14:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.AnnualGeneralMeeting);
                break;
            case 15:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.OrdinaryGeneralMeeting);
                break;
            case 16:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.TenderOffer);
                break;
            case 17:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.IntermediateSecurityDistribution);
                break;
            case 18:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.StockSplit);
                break;
            case 19:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.ReverseStockSplit);
                break;
            case 20:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Merger);
                break;
            case 21:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.CapitalIncrease);
                break;
            case 22:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.Delisting);
                break;
            case 23:
                maturity = new CorporateActionEntity.Event.Simple(CorporateActionEntity.Event.Simple.Type.BonusIssue);
                break;
        }
        return maturity == null ? CorporateActionEntity.Event.Unknown.INSTANCE : maturity;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(CorporateActionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CorporateActionMapper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionMapper$Companion;", "", "<init>", "()V", "buildMaturityEvent", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity;", "from", "Lcom/moneyfarm/data/publicApi/instruments/CorporateAction;", "type", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity$Event$Maturity$Type;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CorporateActionEntity.Event.Maturity buildMaturityEvent(CorporateAction from, CorporateActionEntity.Event.Maturity.Type type) {
            Date parseDate;
            Intrinsics.checkNotNullParameter(from, "from");
            Intrinsics.checkNotNullParameter(type, "type");
            Date parseDate2 = read.parseDate(from.getEffectiveDate());
            if (parseDate2 == null || (parseDate = read.parseDate(from.getPayDate())) == null) {
                return null;
            }
            return new CorporateActionEntity.Event.Maturity(parseDate2, parseDate, type);
        }
    }
}
