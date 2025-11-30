package com.moneyfarm.sections.instrument.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOAllAssetsFiltersSheetResult.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\fHÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOAllAssetsFiltersSheetResult;", "Landroid/os/Parcelable;", "sort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", "<init>", "(Lcom/moneyfarm/domain/entities/SortTypeEntity;)V", "getSort", "()Lcom/moneyfarm/domain/entities/SortTypeEntity;", "component1", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XOAllAssetsFiltersSheetResult implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<XOAllAssetsFiltersSheetResult> CREATOR = new Creator();
    private final SortTypeEntity<InstrumentsSortFieldEntity> sort;

    /* compiled from: XOAllAssetsFiltersSheetResult.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<XOAllAssetsFiltersSheetResult> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final XOAllAssetsFiltersSheetResult createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new XOAllAssetsFiltersSheetResult((SortTypeEntity) parcel.readParcelable(XOAllAssetsFiltersSheetResult.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final XOAllAssetsFiltersSheetResult[] newArray(int i) {
            return new XOAllAssetsFiltersSheetResult[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XOAllAssetsFiltersSheetResult copy$default(XOAllAssetsFiltersSheetResult xOAllAssetsFiltersSheetResult, SortTypeEntity sortTypeEntity, int i, Object obj) {
        if ((i & 1) != 0) {
            sortTypeEntity = xOAllAssetsFiltersSheetResult.sort;
        }
        return xOAllAssetsFiltersSheetResult.copy(sortTypeEntity);
    }

    public final SortTypeEntity<InstrumentsSortFieldEntity> component1() {
        return this.sort;
    }

    public final XOAllAssetsFiltersSheetResult copy(SortTypeEntity<InstrumentsSortFieldEntity> sort) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        return new XOAllAssetsFiltersSheetResult(sort);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof XOAllAssetsFiltersSheetResult) && Intrinsics.areEqual(this.sort, ((XOAllAssetsFiltersSheetResult) other).sort);
    }

    public int hashCode() {
        return this.sort.hashCode();
    }

    public String toString() {
        return "XOAllAssetsFiltersSheetResult(sort=" + this.sort + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.sort, flags);
    }

    public XOAllAssetsFiltersSheetResult(SortTypeEntity<InstrumentsSortFieldEntity> sort) {
        Intrinsics.checkNotNullParameter(sort, "sort");
        this.sort = sort;
    }

    public final SortTypeEntity<InstrumentsSortFieldEntity> getSort() {
        return this.sort;
    }
}
