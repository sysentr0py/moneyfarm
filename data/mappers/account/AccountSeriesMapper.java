package com.moneyfarm.data.mappers.account;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.publicApi.Series;
import com.moneyfarm.domain.entities.series.SeriesEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AccountSeriesMapper.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"Lcom/moneyfarm/data/mappers/account/AccountSeriesMapper;", "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/Series;", "Lcom/moneyfarm/domain/entities/series/SeriesEntity;", "<init>", "()V", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class AccountSeriesMapper implements Mapper<Series, SeriesEntity> {
    @Override // com.moneyfarm.domain.mapper.Mapper
    public SeriesEntity mapFrom(Series from) {
        Object next;
        String date;
        String date2;
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator<T> it = from.getSeries().iterator();
        Object obj = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                String date3 = ((Series.Serie) next).getDate();
                do {
                    Object next2 = it.next();
                    String date4 = ((Series.Serie) next2).getDate();
                    if (date3.compareTo(date4) > 0) {
                        next = next2;
                        date3 = date4;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        Series.Serie serie = (Series.Serie) next;
        String str = "";
        String str2 = (serie == null || (date2 = serie.getDate()) == null) ? "" : date2;
        Iterator<T> it2 = from.getSeries().iterator();
        if (it2.hasNext()) {
            obj = it2.next();
            if (it2.hasNext()) {
                String date5 = ((Series.Serie) obj).getDate();
                do {
                    Object next3 = it2.next();
                    String date6 = ((Series.Serie) next3).getDate();
                    if (date5.compareTo(date6) < 0) {
                        obj = next3;
                        date5 = date6;
                    }
                } while (it2.hasNext());
            }
        }
        Series.Serie serie2 = (Series.Serie) obj;
        if (serie2 != null && (date = serie2.getDate()) != null) {
            str = date;
        }
        List<Series.Serie> series = from.getSeries();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(series, 10));
        for (Series.Serie serie3 : series) {
            arrayList.add(new SeriesEntity.SeriesItemEntity(serie3.getDate(), serie3.getValue()));
        }
        return new SeriesEntity(str2, str, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public Series mapTo(SeriesEntity to) {
        Intrinsics.checkNotNullParameter(to, "to");
        throw new NotImplementedError("The AccountSeriesMapper doesn't support this mapping direction");
    }
}
