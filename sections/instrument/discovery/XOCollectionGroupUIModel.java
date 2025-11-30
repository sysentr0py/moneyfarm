package com.moneyfarm.sections.instrument.discovery;

import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XOCollectionGroupUIModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u0019B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel;", "", "type", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "state", "Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "", "Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "<init>", "(Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;)V", "getType", "()Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "getState", "()Lcom/moneyfarm/sections/instrument/discovery/XOUIStateModel;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Type", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class XOCollectionGroupUIModel {
    public static final int $stable = 8;
    private final XOUIStateModel<List<Item>> state;
    private final Type type;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ XOCollectionGroupUIModel copy$default(XOCollectionGroupUIModel xOCollectionGroupUIModel, Type type, XOUIStateModel xOUIStateModel, int i, Object obj) {
        if ((i & 1) != 0) {
            type = xOCollectionGroupUIModel.type;
        }
        if ((i & 2) != 0) {
            xOUIStateModel = xOCollectionGroupUIModel.state;
        }
        return xOCollectionGroupUIModel.copy(type, xOUIStateModel);
    }

    /* renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    public final XOUIStateModel<List<Item>> component2() {
        return this.state;
    }

    public final XOCollectionGroupUIModel copy(Type type, XOUIStateModel<? extends List<Item>> state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        return new XOCollectionGroupUIModel(type, state);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof XOCollectionGroupUIModel)) {
            return false;
        }
        XOCollectionGroupUIModel xOCollectionGroupUIModel = (XOCollectionGroupUIModel) other;
        return this.type == xOCollectionGroupUIModel.type && Intrinsics.areEqual(this.state, xOCollectionGroupUIModel.state);
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.state.hashCode();
    }

    public String toString() {
        return "XOCollectionGroupUIModel(type=" + this.type + ", state=" + this.state + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public XOCollectionGroupUIModel(Type type, XOUIStateModel<? extends List<Item>> state) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(state, "state");
        this.type = type;
        this.state = state;
    }

    public final XOUIStateModel<List<Item>> getState() {
        return this.state;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: XOCollectionGroupUIModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Sectors", "Geographies", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Type {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Type[] $VALUES;
        public static final Type Sectors = new Type("Sectors", 0);
        public static final Type Geographies = new Type("Geographies", 1);

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{Sectors, Geographies};
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        private Type(String str, int i) {
        }

        static {
            Type[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: XOCollectionGroupUIModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/XOCollectionGroupUIModel$Item;", "", "collectionId", "", "label", "assetsCount", "", "icon", "Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;)V", "getCollectionId", "()Ljava/lang/String;", "getLabel", "getAssetsCount", "()I", "getIcon", "()Lcom/moneyfarm/sections/instrument/discovery/RemoteIconUIModel;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Item {
        public static final int $stable = 0;
        private final int assetsCount;
        private final String collectionId;
        private final RemoteIconUIModel icon;
        private final String label;

        public static /* synthetic */ Item copy$default(Item item, String str, String str2, int i, RemoteIconUIModel remoteIconUIModel, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = item.collectionId;
            }
            if ((i2 & 2) != 0) {
                str2 = item.label;
            }
            if ((i2 & 4) != 0) {
                i = item.assetsCount;
            }
            if ((i2 & 8) != 0) {
                remoteIconUIModel = item.icon;
            }
            return item.copy(str, str2, i, remoteIconUIModel);
        }

        /* renamed from: component1, reason: from getter */
        public final String getCollectionId() {
            return this.collectionId;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final int getAssetsCount() {
            return this.assetsCount;
        }

        /* renamed from: component4, reason: from getter */
        public final RemoteIconUIModel getIcon() {
            return this.icon;
        }

        public final Item copy(String collectionId, String label, int assetsCount, RemoteIconUIModel icon) {
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Item(collectionId, label, assetsCount, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.areEqual(this.collectionId, item.collectionId) && Intrinsics.areEqual(this.label, item.label) && this.assetsCount == item.assetsCount && Intrinsics.areEqual(this.icon, item.icon);
        }

        public int hashCode() {
            int hashCode = ((((this.collectionId.hashCode() * 31) + this.label.hashCode()) * 31) + Integer.hashCode(this.assetsCount)) * 31;
            RemoteIconUIModel remoteIconUIModel = this.icon;
            return hashCode + (remoteIconUIModel == null ? 0 : remoteIconUIModel.hashCode());
        }

        public String toString() {
            return "Item(collectionId=" + this.collectionId + ", label=" + this.label + ", assetsCount=" + this.assetsCount + ", icon=" + this.icon + ")";
        }

        public Item(String collectionId, String label, int i, RemoteIconUIModel remoteIconUIModel) {
            Intrinsics.checkNotNullParameter(collectionId, "collectionId");
            Intrinsics.checkNotNullParameter(label, "label");
            this.collectionId = collectionId;
            this.label = label;
            this.assetsCount = i;
            this.icon = remoteIconUIModel;
        }

        public final int getAssetsCount() {
            return this.assetsCount;
        }

        public final String getCollectionId() {
            return this.collectionId;
        }

        public final RemoteIconUIModel getIcon() {
            return this.icon;
        }

        public final String getLabel() {
            return this.label;
        }
    }
}
