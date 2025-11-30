package com.moneyfarm.sections.instrument.discovery.advancedFilters.models;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.net.HttpHeaders;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AdvancedFilterGroup.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0004\u0013\u0014\u0015\u0016B\u001b\b\u0004\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u00028\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\u0082\u0001\u0004\u0017\u0018\u0019\u001a¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", ExifInterface.GPS_DIRECTION_TRUE, "", "item", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "<init>", "(Ljava/lang/Object;Z)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getEnabled", "()Z", "id", "", "getId", "()Ljava/lang/String;", "id$delegate", "Lkotlin/Lazy;", "Chip", "CheckBox", "MultiChip", HttpHeaders.RANGE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public abstract class AdvancedFilter<T> {
    public static final int $stable = 8;
    private final boolean enabled;

    /* renamed from: id$delegate, reason: from kotlin metadata */
    private final Lazy id;
    private final T item;

    public /* synthetic */ AdvancedFilter(Object obj, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, z);
    }

    private AdvancedFilter(T t, boolean z) {
        this.item = t;
        this.enabled = z;
        this.id = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                String id_delegate$lambda$0;
                id_delegate$lambda$0 = AdvancedFilter.id_delegate$lambda$0(AdvancedFilter.this);
                return id_delegate$lambda$0;
            }
        });
    }

    public /* synthetic */ AdvancedFilter(Object obj, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, (i & 2) != 0 ? true : z, null);
    }

    public boolean getEnabled() {
        return this.enabled;
    }

    public T getItem() {
        return this.item;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String id_delegate$lambda$0(AdvancedFilter advancedFilter) {
        return String.valueOf(advancedFilter.getItem());
    }

    public final String getId() {
        return (String) this.id.getValue();
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "item", "label", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Chip;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Chip<T> extends AdvancedFilter<T> {
        public static final int $stable = 8;
        private final T item;
        private final String label;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Chip copy$default(Chip chip, Object obj, String str, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = chip.item;
            }
            if ((i & 2) != 0) {
                str = chip.label;
            }
            return chip.copy(obj, str);
        }

        public final T component1() {
            return this.item;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final Chip<T> copy(T item, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Chip<>(item, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chip)) {
                return false;
            }
            Chip chip = (Chip) other;
            return Intrinsics.areEqual(this.item, chip.item) && Intrinsics.areEqual(this.label, chip.label);
        }

        public int hashCode() {
            T t = this.item;
            return ((t == null ? 0 : t.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Chip(item=" + this.item + ", label=" + this.label + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Chip(T t, String label) {
            super(t, false, 2, null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.item = t;
            this.label = label;
        }

        @Override // com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter
        public T getItem() {
            return this.item;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "item", "label", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$CheckBox;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class CheckBox<T> extends AdvancedFilter<T> {
        public static final int $stable = 8;
        private final T item;
        private final String label;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CheckBox copy$default(CheckBox checkBox, Object obj, String str, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = checkBox.item;
            }
            if ((i & 2) != 0) {
                str = checkBox.label;
            }
            return checkBox.copy(obj, str);
        }

        public final T component1() {
            return this.item;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final CheckBox<T> copy(T item, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new CheckBox<>(item, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckBox)) {
                return false;
            }
            CheckBox checkBox = (CheckBox) other;
            return Intrinsics.areEqual(this.item, checkBox.item) && Intrinsics.areEqual(this.label, checkBox.label);
        }

        public int hashCode() {
            T t = this.item;
            return ((t == null ? 0 : t.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "CheckBox(item=" + this.item + ", label=" + this.label + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CheckBox(T t, String label) {
            super(t, false, 2, null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.item = t;
            this.label = label;
        }

        @Override // com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter
        public T getItem() {
            return this.item;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\r\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "item", "label", "", "<init>", "(Ljava/lang/Object;Ljava/lang/String;)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getLabel", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/String;)Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$MultiChip;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class MultiChip<T> extends AdvancedFilter<T> {
        public static final int $stable = 8;
        private final T item;
        private final String label;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MultiChip copy$default(MultiChip multiChip, Object obj, String str, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = multiChip.item;
            }
            if ((i & 2) != 0) {
                str = multiChip.label;
            }
            return multiChip.copy(obj, str);
        }

        public final T component1() {
            return this.item;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public final MultiChip<T> copy(T item, String label) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new MultiChip<>(item, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MultiChip)) {
                return false;
            }
            MultiChip multiChip = (MultiChip) other;
            return Intrinsics.areEqual(this.item, multiChip.item) && Intrinsics.areEqual(this.label, multiChip.label);
        }

        public int hashCode() {
            T t = this.item;
            return ((t == null ? 0 : t.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "MultiChip(item=" + this.item + ", label=" + this.label + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultiChip(T t, String label) {
            super(t, false, 2, null);
            Intrinsics.checkNotNullParameter(label, "label");
            this.item = t;
            this.label = label;
        }

        @Override // com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter
        public T getItem() {
            return this.item;
        }

        public final String getLabel() {
            return this.label;
        }
    }

    /* compiled from: AdvancedFilterGroup.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B7\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010\u0015\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012JJ\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter;", "item", "minOuter", "", "maxOuter", "minInner", "maxInner", "<init>", "(Ljava/lang/Object;FFLjava/lang/Float;Ljava/lang/Float;)V", "getItem", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getMinOuter", "()F", "getMaxOuter", "getMinInner", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMaxInner", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Object;FFLjava/lang/Float;Ljava/lang/Float;)Lcom/moneyfarm/sections/instrument/discovery/advancedFilters/models/AdvancedFilter$Range;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class Range<T> extends AdvancedFilter<T> {
        public static final int $stable = 8;
        private final T item;
        private final Float maxInner;
        private final float maxOuter;
        private final Float minInner;
        private final float minOuter;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Range copy$default(Range range, Object obj, float f, float f2, Float f3, Float f4, int i, Object obj2) {
            T t = obj;
            if ((i & 1) != 0) {
                t = range.item;
            }
            if ((i & 2) != 0) {
                f = range.minOuter;
            }
            if ((i & 4) != 0) {
                f2 = range.maxOuter;
            }
            if ((i & 8) != 0) {
                f3 = range.minInner;
            }
            if ((i & 16) != 0) {
                f4 = range.maxInner;
            }
            Float f5 = f4;
            float f6 = f2;
            return range.copy(t, f, f6, f3, f5);
        }

        public final T component1() {
            return this.item;
        }

        /* renamed from: component2, reason: from getter */
        public final float getMinOuter() {
            return this.minOuter;
        }

        /* renamed from: component3, reason: from getter */
        public final float getMaxOuter() {
            return this.maxOuter;
        }

        /* renamed from: component4, reason: from getter */
        public final Float getMinInner() {
            return this.minInner;
        }

        /* renamed from: component5, reason: from getter */
        public final Float getMaxInner() {
            return this.maxInner;
        }

        public final Range<T> copy(T item, float minOuter, float maxOuter, Float minInner, Float maxInner) {
            return new Range<>(item, minOuter, maxOuter, minInner, maxInner);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Range)) {
                return false;
            }
            Range range = (Range) other;
            return Intrinsics.areEqual(this.item, range.item) && Float.compare(this.minOuter, range.minOuter) == 0 && Float.compare(this.maxOuter, range.maxOuter) == 0 && Intrinsics.areEqual((Object) this.minInner, (Object) range.minInner) && Intrinsics.areEqual((Object) this.maxInner, (Object) range.maxInner);
        }

        public int hashCode() {
            T t = this.item;
            int hashCode = (((((t == null ? 0 : t.hashCode()) * 31) + Float.hashCode(this.minOuter)) * 31) + Float.hashCode(this.maxOuter)) * 31;
            Float f = this.minInner;
            int hashCode2 = (hashCode + (f == null ? 0 : f.hashCode())) * 31;
            Float f2 = this.maxInner;
            return hashCode2 + (f2 != null ? f2.hashCode() : 0);
        }

        public String toString() {
            return "Range(item=" + this.item + ", minOuter=" + this.minOuter + ", maxOuter=" + this.maxOuter + ", minInner=" + this.minInner + ", maxInner=" + this.maxInner + ")";
        }

        public Range(T t, float f, float f2, Float f3, Float f4) {
            super(t, false, 2, null);
            this.item = t;
            this.minOuter = f;
            this.maxOuter = f2;
            this.minInner = f3;
            this.maxInner = f4;
        }

        public /* synthetic */ Range(Object obj, float f, float f2, Float f3, Float f4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, f, f2, (i & 8) != 0 ? null : f3, (i & 16) != 0 ? null : f4);
        }

        @Override // com.moneyfarm.sections.instrument.discovery.advancedFilters.models.AdvancedFilter
        public T getItem() {
            return this.item;
        }

        public final Float getMaxInner() {
            return this.maxInner;
        }

        public final float getMaxOuter() {
            return this.maxOuter;
        }

        public final Float getMinInner() {
            return this.minInner;
        }

        public final float getMinOuter() {
            return this.minOuter;
        }
    }
}
