package com.moneyfarm.data.mappers;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.moneyfarm.data.publicApi.PaginateResponse;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.mapper.Mapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PaginateMapper.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00010\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0016R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/moneyfarm/data/mappers/PaginateMapper;", "M", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/domain/mapper/Mapper;", "Lcom/moneyfarm/data/publicApi/PaginateResponse;", "Lcom/moneyfarm/domain/entities/PaginateEntity;", "mapper", "<init>", "(Lcom/moneyfarm/domain/mapper/Mapper;)V", "getMapper", "()Lcom/moneyfarm/domain/mapper/Mapper;", "mapFrom", "from", "mapTo", TypedValues.TransitionType.S_TO, "data_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PaginateMapper<M, T> implements Mapper<PaginateResponse<M>, PaginateEntity<T>> {
    private final Mapper<M, T> mapper;

    public PaginateMapper(Mapper<M, T> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.mapper = mapper;
    }

    public final Mapper<M, T> getMapper() {
        return this.mapper;
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaginateEntity<T> mapFrom(PaginateResponse<M> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        int page = from.getPage();
        int pageSize = from.getPageSize();
        int totalItems = from.getTotalItems();
        List<M> items = from.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(this.mapper.mapFrom(it.next()));
        }
        return new PaginateEntity<>(page, pageSize, totalItems, arrayList);
    }

    @Override // com.moneyfarm.domain.mapper.Mapper
    public PaginateResponse<M> mapTo(PaginateEntity<T> to) {
        Intrinsics.checkNotNullParameter(to, "to");
        int page = to.getPage();
        int pageSize = to.getPageSize();
        int totalItems = to.getTotalItems();
        List<T> items = to.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(this.mapper.mapTo(it.next()));
        }
        return new PaginateResponse<>(page, pageSize, totalItems, arrayList);
    }
}
