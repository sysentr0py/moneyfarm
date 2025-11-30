package com.moneyfarm.ui;

import android.R;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HorizontalScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.moneyfarm.databinding.UiComponentMfChipGroupBinding;
import com.moneyfarm.databinding.UiComponentMfChipGroupItemBinding;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfChipGroup.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001:\u0001)B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00132\b\b\u0002\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001f\u001a\u00020\u001a2\b\u0010 \u001a\u0004\u0018\u00010!J\u0018\u0010\"\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u001cH\u0002J\b\u0010$\u001a\u00020\u001aH\u0002J\u0014\u0010%\u001a\u00020\u001a*\u00020\u00112\u0006\u0010&\u001a\u00020\u001eH\u0002J\u000e\u0010'\u001a\u00020\u001a2\u0006\u0010(\u001a\u00020\u0007R\u0016\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R0\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006*"}, d2 = {"Lcom/moneyfarm/ui/MfChipGroup;", "Landroid/widget/HorizontalScrollView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "inflater", "Landroid/view/LayoutInflater;", "kotlin.jvm.PlatformType", "binding", "Lcom/moneyfarm/databinding/UiComponentMfChipGroupBinding;", "chipBindings", "", "Lcom/moneyfarm/databinding/UiComponentMfChipGroupItemBinding;", "value", "", "selectedIds", "getSelectedIds", "()Ljava/util/List;", "setSelectedIds", "(Ljava/util/List;)V", "setItems", "", "items", "Lcom/moneyfarm/ui/MfChipGroup$Item;", "multiSelect", "", "setOnCheckedStateChangeListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/google/android/material/chip/ChipGroup$OnCheckedStateChangeListener;", "inflateItem", "item", "updateAllGradients", "updateGradient", "isChecked", "smoothScrollToPosition", "position", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MfChipGroup extends HorizontalScrollView {
    public static final int $stable = 8;
    private final UiComponentMfChipGroupBinding binding;
    private final Map<Integer, UiComponentMfChipGroupItemBinding> chipBindings;
    private final LayoutInflater inflater;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MfChipGroup(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MfChipGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfChipGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater from = LayoutInflater.from(context);
        this.inflater = from;
        UiComponentMfChipGroupBinding inflate = UiComponentMfChipGroupBinding.inflate(from, this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        this.chipBindings = new LinkedHashMap();
    }

    public /* synthetic */ MfChipGroup(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final List<Integer> getSelectedIds() {
        List<Integer> checkedChipIds = this.binding.chipGroup.getCheckedChipIds();
        Intrinsics.checkNotNullExpressionValue(checkedChipIds, "getCheckedChipIds(...)");
        return checkedChipIds;
    }

    public final void setSelectedIds(List<Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.binding.chipGroup.clearCheck();
        Iterator<T> it = value.iterator();
        while (it.hasNext()) {
            this.binding.chipGroup.check(((Number) it.next()).intValue());
        }
        updateAllGradients();
    }

    public static /* synthetic */ void setItems$default(MfChipGroup mfChipGroup, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        mfChipGroup.setItems(list, z);
    }

    public final void setItems(List<Item> items, boolean multiSelect) {
        Intrinsics.checkNotNullParameter(items, "items");
        ChipGroup chipGroup = this.binding.chipGroup;
        chipGroup.removeAllViews();
        this.chipBindings.clear();
        chipGroup.setSingleSelection(!multiSelect);
        for (Item item : items) {
            LayoutInflater inflater = this.inflater;
            Intrinsics.checkNotNullExpressionValue(inflater, "inflater");
            UiComponentMfChipGroupItemBinding inflateItem = inflateItem(inflater, item);
            this.chipBindings.put(Integer.valueOf(item.getId()), inflateItem);
            Chip root = inflateItem.getRoot();
            root.setId(item.getId());
            chipGroup.addView(root);
        }
    }

    public final void setOnCheckedStateChangeListener(final ChipGroup.OnCheckedStateChangeListener listener) {
        this.binding.chipGroup.setOnCheckedStateChangeListener(new ChipGroup.OnCheckedStateChangeListener() { // from class: com.moneyfarm.ui.MfChipGroup$$ExternalSyntheticLambda0
            @Override // com.google.android.material.chip.ChipGroup.OnCheckedStateChangeListener
            public final void onCheckedChanged(ChipGroup chipGroup, List list) {
                MfChipGroup.setOnCheckedStateChangeListener$lambda$4(MfChipGroup.this, listener, chipGroup, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setOnCheckedStateChangeListener$lambda$4(MfChipGroup mfChipGroup, ChipGroup.OnCheckedStateChangeListener onCheckedStateChangeListener, ChipGroup group, List checkedIds) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(checkedIds, "checkedIds");
        mfChipGroup.updateAllGradients();
        if (onCheckedStateChangeListener != null) {
            onCheckedStateChangeListener.onCheckedChanged(group, checkedIds);
        }
    }

    private final UiComponentMfChipGroupItemBinding inflateItem(LayoutInflater inflater, Item item) {
        final UiComponentMfChipGroupItemBinding inflate = UiComponentMfChipGroupItemBinding.inflate(inflater, this, false);
        inflate.getRoot().setText(item.getLabel());
        IconInterface icon = item.getIcon();
        if (icon != null) {
            Chip root = inflate.getRoot();
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            root.setChipIcon(IconInterface.drawable$default(icon, context, Unicons.Common.InfoCircleSmall.getSize(), 0, R.color.white, 4, null));
        }
        inflate.getRoot().setTag(com.moneyfarm.R.id.tag_has_gradient, Boolean.valueOf(item.getHasGradientText()));
        if (item.getHasGradientText()) {
            inflate.getRoot().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.moneyfarm.ui.MfChipGroup$inflateItem$1$2
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    UiComponentMfChipGroupItemBinding.this.getRoot().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    MfChipGroup mfChipGroup = this;
                    UiComponentMfChipGroupItemBinding uiComponentMfChipGroupItemBinding = UiComponentMfChipGroupItemBinding.this;
                    Intrinsics.checkNotNull(uiComponentMfChipGroupItemBinding);
                    mfChipGroup.updateGradient(uiComponentMfChipGroupItemBinding, UiComponentMfChipGroupItemBinding.this.getRoot().isChecked());
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        return inflate;
    }

    private final void updateAllGradients() {
        for (UiComponentMfChipGroupItemBinding uiComponentMfChipGroupItemBinding : this.chipBindings.values()) {
            Object tag = uiComponentMfChipGroupItemBinding.getRoot().getTag(com.moneyfarm.R.id.tag_has_gradient);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null ? bool.booleanValue() : false) {
                updateGradient(uiComponentMfChipGroupItemBinding, uiComponentMfChipGroupItemBinding.getRoot().isChecked());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateGradient(UiComponentMfChipGroupItemBinding uiComponentMfChipGroupItemBinding, boolean z) {
        if (z) {
            uiComponentMfChipGroupItemBinding.getRoot().getPaint().setShader(null);
            uiComponentMfChipGroupItemBinding.getRoot().invalidate();
        } else {
            uiComponentMfChipGroupItemBinding.getRoot().getPaint().setShader(new LinearGradient(0.0f, 0.0f, uiComponentMfChipGroupItemBinding.getRoot().getPaint().measureText(uiComponentMfChipGroupItemBinding.getRoot().getText().toString()), 0.0f, new int[]{getContext().getColor(com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular), getContext().getColor(com.moneyfarm.designSystem.R.color.AccentTokenPrimaryRegular), getContext().getColor(com.moneyfarm.designSystem.R.color.AccentTokenSecondaryRegular)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
            uiComponentMfChipGroupItemBinding.getRoot().invalidate();
        }
    }

    public final void smoothScrollToPosition(int position) {
        Integer valueOf;
        final View childAt = this.binding.chipGroup.getChildAt(position);
        if (childAt == null) {
            return;
        }
        if (childAt.getLeft() - getScrollX() < getLeft()) {
            valueOf = Integer.valueOf(childAt.getLeft() - getPaddingLeft());
        } else {
            valueOf = childAt.getRight() - getScrollX() > getRight() ? Integer.valueOf((childAt.getRight() - getRight()) + getPaddingLeft() + (getPaddingRight() * 2)) : null;
        }
        if (valueOf != null) {
            final int intValue = valueOf.intValue();
            post(new Runnable() { // from class: com.moneyfarm.ui.MfChipGroup$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    MfChipGroup.smoothScrollToPosition$lambda$9$lambda$8(MfChipGroup.this, intValue, childAt);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToPosition$lambda$9$lambda$8(MfChipGroup mfChipGroup, int i, View view) {
        mfChipGroup.smoothScrollTo(i, view.getTop());
    }

    /* compiled from: MfChipGroup.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J3\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ui/MfChipGroup$Item;", "", "id", "", "label", "", "icon", "Lcom/moneyfarm/ds/IconInterface;", "hasGradientText", "", "<init>", "(ILjava/lang/String;Lcom/moneyfarm/ds/IconInterface;Z)V", "getId", "()I", "getLabel", "()Ljava/lang/String;", "getIcon", "()Lcom/moneyfarm/ds/IconInterface;", "getHasGradientText", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Item {
        public static final int $stable = 8;
        private final boolean hasGradientText;
        private final IconInterface icon;
        private final int id;
        private final String label;

        public static /* synthetic */ Item copy$default(Item item, int i, String str, IconInterface iconInterface, boolean z, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = item.id;
            }
            if ((i2 & 2) != 0) {
                str = item.label;
            }
            if ((i2 & 4) != 0) {
                iconInterface = item.icon;
            }
            if ((i2 & 8) != 0) {
                z = item.hasGradientText;
            }
            return item.copy(i, str, iconInterface, z);
        }

        /* renamed from: component1, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* renamed from: component3, reason: from getter */
        public final IconInterface getIcon() {
            return this.icon;
        }

        /* renamed from: component4, reason: from getter */
        public final boolean getHasGradientText() {
            return this.hasGradientText;
        }

        public final Item copy(int id, String label, IconInterface icon, boolean hasGradientText) {
            Intrinsics.checkNotNullParameter(label, "label");
            return new Item(id, label, icon, hasGradientText);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return this.id == item.id && Intrinsics.areEqual(this.label, item.label) && Intrinsics.areEqual(this.icon, item.icon) && this.hasGradientText == item.hasGradientText;
        }

        public int hashCode() {
            int hashCode = ((Integer.hashCode(this.id) * 31) + this.label.hashCode()) * 31;
            IconInterface iconInterface = this.icon;
            return ((hashCode + (iconInterface == null ? 0 : iconInterface.hashCode())) * 31) + Boolean.hashCode(this.hasGradientText);
        }

        public String toString() {
            return "Item(id=" + this.id + ", label=" + this.label + ", icon=" + this.icon + ", hasGradientText=" + this.hasGradientText + ")";
        }

        public Item(int i, String label, IconInterface iconInterface, boolean z) {
            Intrinsics.checkNotNullParameter(label, "label");
            this.id = i;
            this.label = label;
            this.icon = iconInterface;
            this.hasGradientText = z;
        }

        public /* synthetic */ Item(int i, String str, IconInterface iconInterface, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(i, str, (i2 & 4) != 0 ? null : iconInterface, (i2 & 8) != 0 ? false : z);
        }

        public final boolean getHasGradientText() {
            return this.hasGradientText;
        }

        public final IconInterface getIcon() {
            return this.icon;
        }

        public final int getId() {
            return this.id;
        }

        public final String getLabel() {
            return this.label;
        }
    }
}
