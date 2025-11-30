package com.moneyfarm.sections.wizard.components;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.sections.wizard.components.address.AddressIT;
import com.moneyfarm.sections.wizard.components.address.AddressUK;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMAddress;
import com.onfido.android.sdk.capture.config.MediaCallbackResultReceiver;
import defpackage.getReadableAddress;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AddressComponent.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/AddressComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "mAddressIT", "Lcom/moneyfarm/sections/wizard/components/address/AddressIT;", "mAddressUK", "Lcom/moneyfarm/sections/wizard/components/address/AddressUK;", "multiComponentPage", "getMultiComponentPage", "()Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "contentWrapper", "getContentWrapper", "()Landroid/view/ViewGroup;", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class AddressComponent extends AbsComponent {
    public static final int $stable = 8;
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    private AddressIT mAddressIT;
    private AddressUK mAddressUK;

    /* compiled from: AddressComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Platform.values().length];
            try {
                iArr[Platform.UK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Platform.IT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ AddressComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, datamanager);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AddressComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        this.itemView.setId(R.id.wizard_address_component);
    }

    public final MultiComponentPageDelegate getMultiComponentPage() {
        return getParent();
    }

    public final ViewGroup getContentWrapper() {
        LinearLayout contentWrapper = this.binding.contentWrapper;
        Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
        return contentWrapper;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMAddress) {
            this.binding.contentWrapper.removeAllViews();
            Platform.Companion companion = Platform.INSTANCE;
            Object param = component.getParam(MediaCallbackResultReceiver.KEY_COUNTRY);
            Platform fromKeyOrNull = getReadableAddress.fromKeyOrNull(companion, param instanceof String ? (String) param : null);
            int i = fromKeyOrNull == null ? -1 : WhenMappings.$EnumSwitchMapping$0[fromKeyOrNull.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    this.mAddressIT = null;
                    this.mAddressUK = new AddressUK(this, (VMAddress) component, this.datamanager);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.mAddressUK = null;
                    this.mAddressIT = new AddressIT(this, (VMAddress) component, this.datamanager);
                }
            }
        }
    }
}
