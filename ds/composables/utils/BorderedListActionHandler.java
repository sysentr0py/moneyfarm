package com.moneyfarm.ds.composables.utils;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.composables.models.BorderedListData;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BorderedListActionHandler.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0018\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\nJ\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001b\u0010\u0019\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J\u001b\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0003JQ\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u00062\u001a\b\u0002\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R \u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R#\u0010\u0005\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R#\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/ds/composables/utils/BorderedListActionHandler;", "", "data", "", "Lcom/moneyfarm/ds/composables/models/BorderedListData;", "onExpandableChanged", "Lkotlin/Function1;", "", "onInfo", "Lkotlin/Function2;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Item;", "Lcom/moneyfarm/ds/composables/models/BorderedListData$Action$Info;", "<init>", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "getData", "()Ljava/util/List;", "setData", "(Ljava/util/List;)V", "getOnExpandableChanged", "()Lkotlin/jvm/functions/Function1;", "getOnInfo", "()Lkotlin/jvm/functions/Function2;", "onAction", "item", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class BorderedListActionHandler {
    public static final int $stable = 8;
    private List<? extends BorderedListData> data;
    private final Function1<List<? extends BorderedListData>, Unit> onExpandableChanged;
    private final Function2<BorderedListData.Item, BorderedListData.Action.Info, Unit> onInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BorderedListActionHandler copy$default(BorderedListActionHandler borderedListActionHandler, List list, Function1 function1, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = borderedListActionHandler.data;
        }
        if ((i & 2) != 0) {
            function1 = borderedListActionHandler.onExpandableChanged;
        }
        if ((i & 4) != 0) {
            function2 = borderedListActionHandler.onInfo;
        }
        return borderedListActionHandler.copy(list, function1, function2);
    }

    public final List<BorderedListData> component1() {
        return this.data;
    }

    public final Function1<List<? extends BorderedListData>, Unit> component2() {
        return this.onExpandableChanged;
    }

    public final Function2<BorderedListData.Item, BorderedListData.Action.Info, Unit> component3() {
        return this.onInfo;
    }

    public final BorderedListActionHandler copy(List<? extends BorderedListData> data, Function1<? super List<? extends BorderedListData>, Unit> onExpandableChanged, Function2<? super BorderedListData.Item, ? super BorderedListData.Action.Info, Unit> onInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onExpandableChanged, "onExpandableChanged");
        Intrinsics.checkNotNullParameter(onInfo, "onInfo");
        return new BorderedListActionHandler(data, onExpandableChanged, onInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BorderedListActionHandler)) {
            return false;
        }
        BorderedListActionHandler borderedListActionHandler = (BorderedListActionHandler) other;
        return Intrinsics.areEqual(this.data, borderedListActionHandler.data) && Intrinsics.areEqual(this.onExpandableChanged, borderedListActionHandler.onExpandableChanged) && Intrinsics.areEqual(this.onInfo, borderedListActionHandler.onInfo);
    }

    public int hashCode() {
        return (((this.data.hashCode() * 31) + this.onExpandableChanged.hashCode()) * 31) + this.onInfo.hashCode();
    }

    public String toString() {
        return "BorderedListActionHandler(data=" + this.data + ", onExpandableChanged=" + this.onExpandableChanged + ", onInfo=" + this.onInfo + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BorderedListActionHandler(List<? extends BorderedListData> data, Function1<? super List<? extends BorderedListData>, Unit> onExpandableChanged, Function2<? super BorderedListData.Item, ? super BorderedListData.Action.Info, Unit> onInfo) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onExpandableChanged, "onExpandableChanged");
        Intrinsics.checkNotNullParameter(onInfo, "onInfo");
        this.data = data;
        this.onExpandableChanged = onExpandableChanged;
        this.onInfo = onInfo;
    }

    public final List<BorderedListData> getData() {
        return this.data;
    }

    public final Function1<List<? extends BorderedListData>, Unit> getOnExpandableChanged() {
        return this.onExpandableChanged;
    }

    public final Function2<BorderedListData.Item, BorderedListData.Action.Info, Unit> getOnInfo() {
        return this.onInfo;
    }

    public final void setData(List<? extends BorderedListData> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.data = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onAction(BorderedListData.Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        BorderedListData.Action action = item.getAction();
        if (action instanceof BorderedListData.Action.None) {
            return;
        }
        if (action instanceof BorderedListData.Action.Expandable) {
            List<BorderedListData> onAction$editItem$5 = onAction$editItem$5(this.data, action, item);
            this.data = onAction$editItem$5;
            this.onExpandableChanged.invoke(onAction$editItem$5);
        } else {
            if (!(action instanceof BorderedListData.Action.Info)) {
                throw new NoWhenBranchMatchedException();
            }
            this.onInfo.invoke(item, action);
        }
    }

    private static final List<BorderedListData.Item> onAction$editItem(List<BorderedListData.Item> list, BorderedListData.Action action, BorderedListData.Item item) {
        List<BorderedListData.Item> mutableList = CollectionsKt.toMutableList((Collection) list);
        if (mutableList.contains(item)) {
            mutableList.set(mutableList.indexOf(item), BorderedListData.Item.m12292copytmvHTy4$default(item, null, null, null, null, null, null, ((BorderedListData.Action.Expandable) action).copy(!r0.getExpanded()), null, 191, null));
            return mutableList;
        }
        List<BorderedListData.Item> list2 = mutableList;
        int i = 0;
        for (Object obj : list2) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            if (mutableList.contains(item)) {
                mutableList.set(mutableList.indexOf(item), BorderedListData.Item.m12292copytmvHTy4$default(item, null, null, null, null, null, null, ((BorderedListData.Action.Expandable) action).copy(!r3.getExpanded()), null, 191, null));
            } else {
                int i3 = 0;
                for (Object obj2 : list2) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    BorderedListData.Item item2 = (BorderedListData.Item) obj2;
                    mutableList.set(i3, BorderedListData.Item.m12292copytmvHTy4$default(item2, null, null, null, null, null, null, null, onAction$editItem(item2.getChildItems(), action, item), 127, null));
                    i3 = i4;
                }
            }
            i = i2;
        }
        return mutableList;
    }

    private static final List<BorderedListData> onAction$editItem$5(List<? extends BorderedListData> list, BorderedListData.Action action, BorderedListData borderedListData) {
        List<BorderedListData> mutableList = CollectionsKt.toMutableList((Collection) list);
        if (borderedListData instanceof BorderedListData.WrapperItem) {
            throw new IllegalArgumentException("WrapperItem can't change its state! Check your code!");
        }
        if (!(borderedListData instanceof BorderedListData.Item)) {
            throw new NoWhenBranchMatchedException();
        }
        if (mutableList.contains(borderedListData)) {
            mutableList.set(mutableList.indexOf(borderedListData), BorderedListData.Item.m12292copytmvHTy4$default((BorderedListData.Item) borderedListData, null, null, null, null, null, null, ((BorderedListData.Action.Expandable) action).copy(!r0.getExpanded()), null, 191, null));
            return mutableList;
        }
        int i = 0;
        for (Object obj : mutableList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            BorderedListData borderedListData2 = (BorderedListData) obj;
            if (borderedListData2 instanceof BorderedListData.WrapperItem) {
                BorderedListData.WrapperItem wrapperItem = (BorderedListData.WrapperItem) borderedListData2;
                mutableList.set(i, BorderedListData.WrapperItem.copy$default(wrapperItem, null, onAction$editItem(wrapperItem.getItems(), action, (BorderedListData.Item) borderedListData), 1, null));
            } else {
                if (!(borderedListData2 instanceof BorderedListData.Item)) {
                    throw new NoWhenBranchMatchedException();
                }
                BorderedListData.Item item = (BorderedListData.Item) borderedListData2;
                mutableList.set(i, BorderedListData.Item.m12292copytmvHTy4$default(item, null, null, null, null, null, null, null, onAction$editItem(item.getChildItems(), action, (BorderedListData.Item) borderedListData), 127, null));
            }
            i = i2;
        }
        return mutableList;
    }
}
