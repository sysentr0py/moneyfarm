package com.moneyfarm.sections.quickactions;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.webkit.Profile;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.protocol.Request;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: QuickActionUIModel.kt */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0002>?B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0004HÆ\u0003J\u0010\u0010%\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b&\u0010\u0017J\u0010\u0010'\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b(\u0010\u0017J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\tHÆ\u0003J\t\u0010*\u001a\u00020\u000bHÆ\u0003J\t\u0010+\u001a\u00020\rHÆ\u0003J\u0011\u0010,\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0011HÆ\u0003Jv\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001¢\u0006\u0004\b/\u00100J\u0006\u00101\u001a\u000202J\u0013\u00103\u001a\u00020\u000b2\b\u00104\u001a\u0004\u0018\u000105HÖ\u0003J\t\u00106\u001a\u000202HÖ\u0001J\t\u00107\u001a\u000208HÖ\u0001J\u0016\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u000202R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u00020\u0006¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#¨\u0006@"}, d2 = {"Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "CustomActionType", "Landroid/os/Parcelable;", "icon", "Lcom/moneyfarm/ds/IconInterface;", "label", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "description", "clickAction", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "", "behaviour", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;", "tags", "", "trackingEvent", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "<init>", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;ZLcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;Ljava/util/List;Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getLabel-JxLJQgU", "()Ljava/lang/String;", "Ljava/lang/String;", "getDescription-JxLJQgU", "getClickAction", "()Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "getEnabled", "()Z", "getBehaviour", "()Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;", "getTags", "()Ljava/util/List;", "getTrackingEvent", "()Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "component1", "component2", "component2-JxLJQgU", "component3", "component3-JxLJQgU", "component4", "component5", "component6", "component7", "component8", "copy", "copy-M293_p8", "(Lcom/moneyfarm/ds/IconInterface;Ljava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;ZLcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;Ljava/util/List;Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;)Lcom/moneyfarm/sections/quickactions/QuickActionUIModel;", "describeContents", "", "equals", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Behaviour", "ClickAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* data */ class QuickActionUIModel<CustomActionType extends Parcelable> implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<QuickActionUIModel<?>> CREATOR = new Creator();
    private final Behaviour behaviour;
    private final ClickAction<CustomActionType> clickAction;
    private final String description;
    private final boolean enabled;
    private final IconInterface icon;
    private final String label;
    private final List<MfSSmithersKey> tags;
    private final ITrackableEvent trackingEvent;

    /* compiled from: QuickActionUIModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Creator implements Parcelable.Creator<QuickActionUIModel<?>> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickActionUIModel<?> createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            IconInterface iconInterface = (IconInterface) parcel.readParcelable(QuickActionUIModel.class.getClassLoader());
            String m12710unboximpl = ((MfSSmithersKey) parcel.readParcelable(QuickActionUIModel.class.getClassLoader())).m12710unboximpl();
            String m12710unboximpl2 = ((MfSSmithersKey) parcel.readParcelable(QuickActionUIModel.class.getClassLoader())).m12710unboximpl();
            ClickAction clickAction = (ClickAction) parcel.readParcelable(QuickActionUIModel.class.getClassLoader());
            boolean z = parcel.readInt() != 0;
            Behaviour valueOf = Behaviour.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i = 0; i != readInt; i++) {
                    arrayList2.add(parcel.readParcelable(QuickActionUIModel.class.getClassLoader()));
                }
                arrayList = arrayList2;
            }
            return new QuickActionUIModel<>(iconInterface, m12710unboximpl, m12710unboximpl2, clickAction, z, valueOf, arrayList, (ITrackableEvent) parcel.readParcelable(QuickActionUIModel.class.getClassLoader()), null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final QuickActionUIModel<?>[] newArray(int i) {
            return new QuickActionUIModel[i];
        }
    }

    public /* synthetic */ QuickActionUIModel(IconInterface iconInterface, String str, String str2, ClickAction clickAction, boolean z, Behaviour behaviour, List list, ITrackableEvent iTrackableEvent, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconInterface, str, str2, clickAction, z, behaviour, list, iTrackableEvent);
    }

    /* renamed from: copy-M293_p8$default, reason: not valid java name */
    public static /* synthetic */ QuickActionUIModel m20623copyM293_p8$default(QuickActionUIModel quickActionUIModel, IconInterface iconInterface, String str, String str2, ClickAction clickAction, boolean z, Behaviour behaviour, List list, ITrackableEvent iTrackableEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            iconInterface = quickActionUIModel.icon;
        }
        if ((i & 2) != 0) {
            str = quickActionUIModel.label;
        }
        if ((i & 4) != 0) {
            str2 = quickActionUIModel.description;
        }
        if ((i & 8) != 0) {
            clickAction = quickActionUIModel.clickAction;
        }
        if ((i & 16) != 0) {
            z = quickActionUIModel.enabled;
        }
        if ((i & 32) != 0) {
            behaviour = quickActionUIModel.behaviour;
        }
        if ((i & 64) != 0) {
            list = quickActionUIModel.tags;
        }
        if ((i & 128) != 0) {
            iTrackableEvent = quickActionUIModel.trackingEvent;
        }
        List list2 = list;
        ITrackableEvent iTrackableEvent2 = iTrackableEvent;
        boolean z2 = z;
        Behaviour behaviour2 = behaviour;
        return quickActionUIModel.m20626copyM293_p8(iconInterface, str, str2, clickAction, z2, behaviour2, list2, iTrackableEvent2);
    }

    /* renamed from: component1, reason: from getter */
    public final IconInterface getIcon() {
        return this.icon;
    }

    /* renamed from: component2-JxLJQgU, reason: not valid java name and from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3-JxLJQgU, reason: not valid java name and from getter */
    public final String getDescription() {
        return this.description;
    }

    public final ClickAction<CustomActionType> component4() {
        return this.clickAction;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component6, reason: from getter */
    public final Behaviour getBehaviour() {
        return this.behaviour;
    }

    public final List<MfSSmithersKey> component7() {
        return this.tags;
    }

    /* renamed from: component8, reason: from getter */
    public final ITrackableEvent getTrackingEvent() {
        return this.trackingEvent;
    }

    /* renamed from: copy-M293_p8, reason: not valid java name */
    public final QuickActionUIModel<CustomActionType> m20626copyM293_p8(IconInterface icon, String label, String description, ClickAction<? extends CustomActionType> clickAction, boolean enabled, Behaviour behaviour, List<MfSSmithersKey> tags, ITrackableEvent trackingEvent) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        Intrinsics.checkNotNullParameter(behaviour, "behaviour");
        return new QuickActionUIModel<>(icon, label, description, clickAction, enabled, behaviour, tags, trackingEvent, null);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QuickActionUIModel)) {
            return false;
        }
        QuickActionUIModel quickActionUIModel = (QuickActionUIModel) other;
        return Intrinsics.areEqual(this.icon, quickActionUIModel.icon) && MfSSmithersKey.m12706equalsimpl0(this.label, quickActionUIModel.label) && MfSSmithersKey.m12706equalsimpl0(this.description, quickActionUIModel.description) && Intrinsics.areEqual(this.clickAction, quickActionUIModel.clickAction) && this.enabled == quickActionUIModel.enabled && this.behaviour == quickActionUIModel.behaviour && Intrinsics.areEqual(this.tags, quickActionUIModel.tags) && Intrinsics.areEqual(this.trackingEvent, quickActionUIModel.trackingEvent);
    }

    public int hashCode() {
        int hashCode = ((((((((((this.icon.hashCode() * 31) + MfSSmithersKey.m12707hashCodeimpl(this.label)) * 31) + MfSSmithersKey.m12707hashCodeimpl(this.description)) * 31) + this.clickAction.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.behaviour.hashCode()) * 31;
        List<MfSSmithersKey> list = this.tags;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        ITrackableEvent iTrackableEvent = this.trackingEvent;
        return hashCode2 + (iTrackableEvent != null ? iTrackableEvent.hashCode() : 0);
    }

    public String toString() {
        return "QuickActionUIModel(icon=" + this.icon + ", label=" + MfSSmithersKey.m12708toStringimpl(this.label) + ", description=" + MfSSmithersKey.m12708toStringimpl(this.description) + ", clickAction=" + this.clickAction + ", enabled=" + this.enabled + ", behaviour=" + this.behaviour + ", tags=" + this.tags + ", trackingEvent=" + this.trackingEvent + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.icon, flags);
        dest.writeParcelable(MfSSmithersKey.m12702boximpl(this.label), flags);
        dest.writeParcelable(MfSSmithersKey.m12702boximpl(this.description), flags);
        dest.writeParcelable(this.clickAction, flags);
        dest.writeInt(this.enabled ? 1 : 0);
        dest.writeString(this.behaviour.name());
        List<MfSSmithersKey> list = this.tags;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<MfSSmithersKey> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), flags);
            }
        }
        dest.writeParcelable(this.trackingEvent, flags);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private QuickActionUIModel(IconInterface icon, String label, String description, ClickAction<? extends CustomActionType> clickAction, boolean z, Behaviour behaviour, List<MfSSmithersKey> list, ITrackableEvent iTrackableEvent) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(clickAction, "clickAction");
        Intrinsics.checkNotNullParameter(behaviour, "behaviour");
        this.icon = icon;
        this.label = label;
        this.description = description;
        this.clickAction = clickAction;
        this.enabled = z;
        this.behaviour = behaviour;
        this.tags = list;
        this.trackingEvent = iTrackableEvent;
    }

    public final IconInterface getIcon() {
        return this.icon;
    }

    /* renamed from: getLabel-JxLJQgU, reason: not valid java name */
    public final String m20628getLabelJxLJQgU() {
        return this.label;
    }

    /* renamed from: getDescription-JxLJQgU, reason: not valid java name */
    public final String m20627getDescriptionJxLJQgU() {
        return this.description;
    }

    public final ClickAction<CustomActionType> getClickAction() {
        return this.clickAction;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public /* synthetic */ QuickActionUIModel(IconInterface iconInterface, String str, String str2, ClickAction clickAction, boolean z, Behaviour behaviour, List list, ITrackableEvent iTrackableEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconInterface, str, str2, clickAction, (i & 16) != 0 ? true : z, (i & 32) != 0 ? Behaviour.Default : behaviour, (i & 64) != 0 ? null : list, (i & 128) != 0 ? null : iTrackableEvent, null);
    }

    public final Behaviour getBehaviour() {
        return this.behaviour;
    }

    public final List<MfSSmithersKey> getTags() {
        return this.tags;
    }

    public final ITrackableEvent getTrackingEvent() {
        return this.trackingEvent;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: QuickActionUIModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$Behaviour;", "", "<init>", "(Ljava/lang/String;I)V", Profile.DEFAULT_PROFILE_NAME, "Collapsed", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Behaviour {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Behaviour[] $VALUES;
        public static final Behaviour Default = new Behaviour(Profile.DEFAULT_PROFILE_NAME, 0);
        public static final Behaviour Collapsed = new Behaviour("Collapsed", 1);

        private static final /* synthetic */ Behaviour[] $values() {
            return new Behaviour[]{Default, Collapsed};
        }

        public static EnumEntries<Behaviour> getEntries() {
            return $ENTRIES;
        }

        public static Behaviour valueOf(String str) {
            return (Behaviour) Enum.valueOf(Behaviour.class, str);
        }

        public static Behaviour[] values() {
            return (Behaviour[]) $VALUES.clone();
        }

        private Behaviour(String str, int i) {
        }

        static {
            Behaviour[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: QuickActionUIModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\n\b\u0001\u0010\u0001 \u0001*\u00020\u00022\u00020\u0002:\u0002\u0003\u0004\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "CustomActionType", "Landroid/os/Parcelable;", "GoToRoute", TypedValues.Custom.NAME, "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$Custom;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$GoToRoute;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface ClickAction<CustomActionType extends Parcelable> extends Parcelable {

        /* compiled from: QuickActionUIModel.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\f\b\u0002\u0010\u0001*\u00020\u0002*\u00020\u0003*\b\b\u0003\u0010\u0004*\u00020\u00032\u00020\u00032\b\u0012\u0004\u0012\u0002H\u00040\u0005B\u000f\u0012\u0006\u0010\u0006\u001a\u00028\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\f\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\r\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00002\b\b\u0002\u0010\u0006\u001a\u00028\u0002HÆ\u0001¢\u0006\u0002\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0013\u0010\u0006\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$GoToRoute;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/moneyfarm/router/AppRoute;", "Landroid/os/Parcelable;", "CustomActionType", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "route", "<init>", "(Lcom/moneyfarm/router/AppRoute;)V", "getRoute", "()Lcom/moneyfarm/router/AppRoute;", "Lcom/moneyfarm/router/AppRoute;", "component1", "copy", "(Lcom/moneyfarm/router/AppRoute;)Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$GoToRoute;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class GoToRoute<T extends AppRoute & Parcelable, CustomActionType extends Parcelable> implements Parcelable, ClickAction<CustomActionType> {
            public static final int $stable = 0;
            public static final Parcelable.Creator<GoToRoute<?, ?>> CREATOR = new Creator();
            private final T route;

            /* compiled from: QuickActionUIModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<GoToRoute<?, ?>> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final GoToRoute<?, ?> createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new GoToRoute<>((AppRoute) parcel.readValue(GoToRoute.class.getClassLoader()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final GoToRoute<?, ?>[] newArray(int i) {
                    return new GoToRoute[i];
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ GoToRoute copy$default(GoToRoute goToRoute, AppRoute appRoute, int i, Object obj) {
                if ((i & 1) != 0) {
                    appRoute = goToRoute.route;
                }
                return goToRoute.copy(appRoute);
            }

            public final T component1() {
                return this.route;
            }

            public final GoToRoute<T, CustomActionType> copy(T route) {
                Intrinsics.checkNotNullParameter(route, "route");
                return new GoToRoute<>(route);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GoToRoute) && Intrinsics.areEqual(this.route, ((GoToRoute) other).route);
            }

            public int hashCode() {
                return this.route.hashCode();
            }

            public String toString() {
                return "GoToRoute(route=" + this.route + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeValue(this.route);
            }

            public GoToRoute(T route) {
                Intrinsics.checkNotNullParameter(route, "route");
                this.route = route;
            }

            public final T getRoute() {
                return this.route;
            }
        }

        /* compiled from: QuickActionUIModel.kt */
        @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u0000*\b\b\u0002\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\n\u001a\u00028\u0002HÆ\u0003¢\u0006\u0002\u0010\bJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00028\u0002HÆ\u0001¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u000eHÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u000eR\u0013\u0010\u0004\u001a\u00028\u0002¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$Custom;", "CustomActionType", "Landroid/os/Parcelable;", "Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction;", "value", "<init>", "(Landroid/os/Parcelable;)V", "getValue", "()Landroid/os/Parcelable;", "Landroid/os/Parcelable;", "component1", "copy", "(Landroid/os/Parcelable;)Lcom/moneyfarm/sections/quickactions/QuickActionUIModel$ClickAction$Custom;", "describeContents", "", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Custom<CustomActionType extends Parcelable> implements ClickAction<CustomActionType> {
            public static final int $stable = 0;
            public static final Parcelable.Creator<Custom<?>> CREATOR = new Creator();
            private final CustomActionType value;

            /* compiled from: QuickActionUIModel.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final class Creator implements Parcelable.Creator<Custom<?>> {
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Custom<?> createFromParcel(Parcel parcel) {
                    Intrinsics.checkNotNullParameter(parcel, "parcel");
                    return new Custom<>(parcel.readParcelable(Custom.class.getClassLoader()));
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.Creator
                public final Custom<?>[] newArray(int i) {
                    return new Custom[i];
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Custom copy$default(Custom custom, Parcelable parcelable, int i, Object obj) {
                if ((i & 1) != 0) {
                    parcelable = custom.value;
                }
                return custom.copy(parcelable);
            }

            public final CustomActionType component1() {
                return this.value;
            }

            public final Custom<CustomActionType> copy(CustomActionType value) {
                Intrinsics.checkNotNullParameter(value, "value");
                return new Custom<>(value);
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Custom) && Intrinsics.areEqual(this.value, ((Custom) other).value);
            }

            public int hashCode() {
                return this.value.hashCode();
            }

            public String toString() {
                return "Custom(value=" + this.value + ")";
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel dest, int flags) {
                Intrinsics.checkNotNullParameter(dest, "dest");
                dest.writeParcelable(this.value, flags);
            }

            public Custom(CustomActionType value) {
                Intrinsics.checkNotNullParameter(value, "value");
                this.value = value;
            }

            public final CustomActionType getValue() {
                return this.value;
            }
        }
    }
}
