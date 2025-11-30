package com.moneyfarm.data.mappers.portfolioInstrument;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.HistoryMarketPriceItem;
import com.moneyfarm.data.utils.MfDateUtils;
import com.moneyfarm.domain.entities.portfolioInstrument.HistoryMarketPriceEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HistoryMarketPriceMapper.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\b\u0012\u0004\u0012\u00020\u00020\u0004¨\u0006\u0005"}, d2 = {"mapToEntity", "Lcom/moneyfarm/domain/entities/portfolioInstrument/HistoryMarketPriceEntity;", "Lcom/moneyfarm/data/publicApi/HistoryMarketPriceItem;", "mapToEntityList", "", "data_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class HistoryMarketPriceMapperKt {
    public static final HistoryMarketPriceEntity mapToEntity(HistoryMarketPriceItem historyMarketPriceItem) {
        Intrinsics.checkNotNullParameter(historyMarketPriceItem, "<this>");
        return new HistoryMarketPriceEntity(MfDateUtils.INSTANCE.parseServerTimestampToLong(historyMarketPriceItem.getDate()), historyMarketPriceItem.getPrice(), false, 4, null);
    }

    public static final List<HistoryMarketPriceEntity> mapToEntityList(List<HistoryMarketPriceItem> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<HistoryMarketPriceItem> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(mapToEntity((HistoryMarketPriceItem) it.next()));
        }
        return arrayList;
    }
}
