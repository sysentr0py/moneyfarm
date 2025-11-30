package com.moneyfarm.data.mappers.trading;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.mappers.UnsupportedMapperSideException;
import com.moneyfarm.data.publicApi.trading.PromoFreeFees;
import com.moneyfarm.domain.entities.trading.PromoFreeFeesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PromoFreeFeesMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/trading/PromoFreeFeesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/trading/PromoFreeFees;", "Lcom/moneyfarm/domain/entities/trading/PromoFreeFeesEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PromoFreeFeesMapper implements Mapper<PromoFreeFees, PromoFreeFeesEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public PromoFreeFeesEntity mapFrom(PromoFreeFees from) {
        Object obj;
        Object obj2;
        List<String> emptyList;
        List<String> emptyList2;
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator<T> it = from.getCashBackFees().iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((PromoFreeFees.CashBackFees) obj2).getType() == PromoFreeFees.CashBackFees.Type.OneOff) {
                break;
            }
        }
        PromoFreeFees.CashBackFees cashBackFees = (PromoFreeFees.CashBackFees) obj2;
        if (cashBackFees == null || (emptyList = cashBackFees.getInstruments()) == null) {
            emptyList = CollectionsKt.emptyList();
        }
        Iterator<T> it2 = from.getCashBackFees().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((PromoFreeFees.CashBackFees) next).getType() == PromoFreeFees.CashBackFees.Type.Recurring) {
                obj = next;
                break;
            }
        }
        PromoFreeFees.CashBackFees cashBackFees2 = (PromoFreeFees.CashBackFees) obj;
        if (cashBackFees2 == null || (emptyList2 = cashBackFees2.getInstruments()) == null) {
            emptyList2 = CollectionsKt.emptyList();
        }
        return new PromoFreeFeesEntity(new PromoFreeFeesEntity.CashBackFees(emptyList, emptyList2));
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PromoFreeFees mapTo(PromoFreeFeesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new UnsupportedMapperSideException();
    }
}
