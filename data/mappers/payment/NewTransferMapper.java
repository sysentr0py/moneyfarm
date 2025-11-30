package com.moneyfarm.data.mappers.payment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.NewSIPPTransferIn;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.payment.NewTransferEntity;
import com.moneyfarm.domain.mapper.Mapper;
import com.moneyfarm.sections.pension.transferonly.screens.TOValueViewModel;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewTransferMapper.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0002H\u0016J\u0010\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0003H\u0016¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/data/mappers/payment/NewTransferMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/legacy/NewSIPPTransferIn;", "Lcom/moneyfarm/domain/entities/payment/NewTransferEntity;", "<init>", "()V", "mapFrom", "", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class NewTransferMapper implements Mapper<NewSIPPTransferIn, NewTransferEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public Void mapFrom(NewSIPPTransferIn from) {
        Intrinsics.checkNotNullParameter(from, "from");
        throw new NotImplementedError("not yet implemented");
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public NewSIPPTransferIn mapTo(NewTransferEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        return new NewSIPPTransferIn((String) null, to.getPolicyNumber(), Intrinsics.areEqual(to.getPartialValue(), BigDecimal.ZERO) ? to.getTotalValue() : to.getPartialValue(), to.getTotalValue(), MfDateUtils.INSTANCE.parseStringDateToIso(to.getValuationDate(), TOValueViewModel.DATE_FORMAT), to.getExternalProviderId(), Intrinsics.areEqual(to.getPartialValue(), BigDecimal.ZERO), false, to.getHasBankruptcyOrder(), to.getHasSafeguardedBenefits(), 129, (DefaultConstructorMarker) null);
    }
}
