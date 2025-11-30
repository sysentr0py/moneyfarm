package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.instruments.CorporateActionElectionOption;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.mapper.Mapper;
import defpackage.read;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.Date;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CorporateActionElectionOptionMapper.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\rH\u0002¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/data/mappers/portfolioInstrument/CorporateActionElectionOptionMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", "", TypedValues.TransitionType.S_TO, "mapCashMovementType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity$CashMovementType;", "Lcom/moneyfarm/data/publicApi/instruments/CorporateActionElectionOption$CashMovementType;", "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class CorporateActionElectionOptionMapper implements Mapper<CorporateActionElectionOption, CorporateActionElectionOptionEntity> {

    /* compiled from: CorporateActionElectionOptionMapper.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CorporateActionElectionOption.CashMovementType.values().length];
            try {
                iArr[CorporateActionElectionOption.CashMovementType.Debit.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CorporateActionElectionOption.CashMovementType.Credit.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public CorporateActionElectionOptionEntity mapFrom(CorporateActionElectionOption from) {
        Intrinsics.checkNotNullParameter(from, "from");
        String id = from.getId();
        String optionCode = from.getOptionCode();
        BigDecimal totalHoldings = from.getTotalHoldings();
        BigDecimal electedHoldings = from.getElectedHoldings();
        boolean isDefaultOption = from.isDefaultOption();
        BigDecimal minExercisableMultipleQuantity = from.getMinExercisableMultipleQuantity();
        BigDecimal minExercisableQuantity = from.getMinExercisableQuantity();
        BigDecimal price = from.getPrice();
        CorporateActionElectionOption.CashMovementType cashMovementType = from.getCashMovementType();
        CorporateActionElectionOptionEntity.CashMovementType mapCashMovementType = cashMovementType != null ? mapCashMovementType(cashMovementType) : null;
        BigDecimal unelectedHoldings = from.getUnelectedHoldings();
        BigDecimal maximumElectableHoldings = from.getMaximumElectableHoldings();
        BigDecimal totalAvailableCash = from.getTotalAvailableCash();
        String payDate = from.getPayDate();
        Date parseDate = payDate != null ? read.parseDate(payDate) : null;
        String replyDeadline = from.getReplyDeadline();
        return new CorporateActionElectionOptionEntity(id, optionCode, totalHoldings, electedHoldings, isDefaultOption, minExercisableMultipleQuantity, minExercisableQuantity, price, mapCashMovementType, unelectedHoldings, maximumElectableHoldings, totalAvailableCash, parseDate, replyDeadline != null ? Instant.parse(replyDeadline) : null);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapTo(CorporateActionElectionOptionEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }

    private final CorporateActionElectionOptionEntity.CashMovementType mapCashMovementType(CorporateActionElectionOption.CashMovementType from) {
        int i = WhenMappings.$EnumSwitchMapping$0[from.ordinal()];
        if (i == 1) {
            return CorporateActionElectionOptionEntity.CashMovementType.Debit;
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return CorporateActionElectionOptionEntity.CashMovementType.Credit;
    }
}
