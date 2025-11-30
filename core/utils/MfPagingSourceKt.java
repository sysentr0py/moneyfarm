package com.moneyfarm.core.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.CachedPagingDataKt;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingData;
import androidx.paging.PagingSource;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: MfPagingSource.kt */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aF\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0004*\u00020\u0005\"\b\b\u0001\u0010\u0003*\u00020\u0005*\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00030\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"paged", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "R", ExifInterface.GPS_DIRECTION_TRUE, "", "Landroidx/paging/PagingSource;", "pagingConfig", "Landroidx/paging/PagingConfig;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "app_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfPagingSourceKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource paged$lambda$0(PagingSource pagingSource) {
        return pagingSource;
    }

    public static final <T, R> Flow<PagingData<R>> paged(final PagingSource<T, R> pagingSource, PagingConfig pagingConfig, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(pagingSource, "<this>");
        Intrinsics.checkNotNullParameter(pagingConfig, "pagingConfig");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        return CachedPagingDataKt.cachedIn(new Pager(pagingConfig, null, new Function0() { // from class: com.moneyfarm.core.utils.MfPagingSourceKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PagingSource paged$lambda$0;
                paged$lambda$0 = MfPagingSourceKt.paged$lambda$0(PagingSource.this);
                return paged$lambda$0;
            }
        }, 2, null).getFlow(), coroutineScope);
    }
}
