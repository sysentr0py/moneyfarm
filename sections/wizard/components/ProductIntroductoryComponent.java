package com.moneyfarm.sections.wizard.components;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryProductIntroductoryBinding;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMProductIntroductory;
import defpackage.isNotAttached;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductIntroductoryComponent.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/ProductIntroductoryComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ProductIntroductoryComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ProductIntroductoryComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    public final UiComponentSimpleContainerBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ProductIntroductoryComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.itemView.setId(R.id.wizard_product_introductory_component);
        LinearLayout linearLayout = binding.contentWrapper;
        linearLayout.setDividerDrawable(ContextCompat.getDrawable(this.itemView.getContext(), com.moneyfarm.designSystem.R.drawable.divider_transparent_8dp));
        linearLayout.setShowDividers(7);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMProductIntroductory) {
            this.binding.contentWrapper.removeAllViews();
            LayoutInflater from = LayoutInflater.from(this.binding.contentWrapper.getContext());
            List<VMProductIntroductory.Attribute> attributes = ((VMProductIntroductory) component).getAttributes();
            if (attributes != null) {
                for (VMProductIntroductory.Attribute attribute : attributes) {
                    LinearLayout linearLayout = this.binding.contentWrapper;
                    EntryProductIntroductoryBinding inflate = EntryProductIntroductoryBinding.inflate(from, this.binding.contentWrapper, false);
                    ImageView icon = inflate.icon;
                    Intrinsics.checkNotNullExpressionValue(icon, "icon");
                    isNotAttached.setImageResourceAndHideIfEmpty(icon, attribute.getIcon());
                    TextView title = inflate.title;
                    Intrinsics.checkNotNullExpressionValue(title, "title");
                    DSExtensionsKt.setTextAndHideIfEmpty(title, attribute.getTitle());
                    TextView text = inflate.text;
                    Intrinsics.checkNotNullExpressionValue(text, "text");
                    DSExtensionsKt.setTextAndHideIfEmpty(text, attribute.getDescription());
                    linearLayout.addView(inflate.getRoot());
                }
            }
        }
    }
}
