package com.moneyfarm.sections.instrument.discovery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.SortTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.InstrumentsSortFieldEntity;
import com.moneyfarm.sections.instrument.discovery.XODiscoveryRoute;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOFiltersUIModel.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOFiltersUIModel;", "Landroid/os/Parcelable;", "selectedSort", "Lcom/moneyfarm/domain/entities/SortTypeEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/InstrumentsSortFieldEntity;", XODiscoveryRoute.AllAssetsFilters.SUPPORTED_SORT_OPTIONS_PARAM, "", "<init>", "(Lcom/moneyfarm/domain/entities/SortTypeEntity;Ljava/util/List;)V", "getSelectedSort", "()Lcom/moneyfarm/domain/entities/SortTypeEntity;", "getSupportedSortOptions", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XOFiltersUIModel implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<XOFiltersUIModel> CREATOR = new Creator();
    private final SortTypeEntity<InstrumentsSortFieldEntity> selectedSort;
    private final List<InstrumentsSortFieldEntity> supportedSortOptions;

    /* compiled from: XOFiltersUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<XOFiltersUIModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final XOFiltersUIModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            SortTypeEntity sortTypeEntity = (SortTypeEntity) parcel.readParcelable(XOFiltersUIModel.class.getClassLoader());
            int readInt = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt);
            for (int i = 0; i != readInt; i++) {
                arrayList.add(parcel.readParcelable(XOFiltersUIModel.class.getClassLoader()));
            }
            return new XOFiltersUIModel(sortTypeEntity, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final XOFiltersUIModel[] newArray(int i) {
            return new XOFiltersUIModel[i];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XOFiltersUIModel copy$default(XOFiltersUIModel xOFiltersUIModel, SortTypeEntity sortTypeEntity, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            sortTypeEntity = xOFiltersUIModel.selectedSort;
        }
        if ((i & 2) != 0) {
            list = xOFiltersUIModel.supportedSortOptions;
        }
        return xOFiltersUIModel.copy(sortTypeEntity, list);
    }

    public final SortTypeEntity<InstrumentsSortFieldEntity> component1() {
        return this.selectedSort;
    }

    public final List<InstrumentsSortFieldEntity> component2() {
        return this.supportedSortOptions;
    }

    public final XOFiltersUIModel copy(SortTypeEntity<InstrumentsSortFieldEntity> selectedSort, List<? extends InstrumentsSortFieldEntity> supportedSortOptions) {
        Intrinsics.checkNotNullParameter(selectedSort, "selectedSort");
        Intrinsics.checkNotNullParameter(supportedSortOptions, "supportedSortOptions");
        return new XOFiltersUIModel(selectedSort, supportedSortOptions);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XOFiltersUIModel)) {
            return false;
        }
        XOFiltersUIModel xOFiltersUIModel = (XOFiltersUIModel) other;
        return Intrinsics.areEqual(this.selectedSort, xOFiltersUIModel.selectedSort) && Intrinsics.areEqual(this.supportedSortOptions, xOFiltersUIModel.supportedSortOptions);
    }

    public int hashCode() {
        return (this.selectedSort.hashCode() * 31) + this.supportedSortOptions.hashCode();
    }

    public String toString() {
        return "XOFiltersUIModel(selectedSort=" + this.selectedSort + ", supportedSortOptions=" + this.supportedSortOptions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.selectedSort, flags);
        List<InstrumentsSortFieldEntity> list = this.supportedSortOptions;
        dest.writeInt(list.size());
        Iterator<InstrumentsSortFieldEntity> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), flags);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XOFiltersUIModel(SortTypeEntity<InstrumentsSortFieldEntity> selectedSort, List<? extends InstrumentsSortFieldEntity> supportedSortOptions) {
        Intrinsics.checkNotNullParameter(selectedSort, "selectedSort");
        Intrinsics.checkNotNullParameter(supportedSortOptions, "supportedSortOptions");
        this.selectedSort = selectedSort;
        this.supportedSortOptions = supportedSortOptions;
    }

    public final SortTypeEntity<InstrumentsSortFieldEntity> getSelectedSort() {
        return this.selectedSort;
    }

    public final List<InstrumentsSortFieldEntity> getSupportedSortOptions() {
        return this.supportedSortOptions;
    }
}
