package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.webkit.ProxyConfig;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.LinkSimple;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDownloadLink;
import com.salesforce.marketingcloud.config.a;
import defpackage.isNotAttached;
import java.net.MalformedURLException;
import java.net.URL;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DownloadLinkComponent.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002J\u0010\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0013H\u0002¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/DownloadLinkComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "view", "Lcom/moneyfarm/ds/components/LinkSimple;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/ds/components/LinkSimple;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getFile", "onRequestPermissionResult", "isGranted", "", "linkHandler", "", "url", "buildUrlWithHost", a.j, "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DownloadLinkComponent extends AbsComponent {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownloadLinkComponent(ViewGroup viewGroup, LinkSimple view, MultiComponentPageDelegate multiPageComponent) {
        super(view, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        this.itemView.setId(R.id.wizard_download_link_component);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        isNotAttached.setupPadding(itemView, Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DownloadLinkComponent(ViewGroup viewGroup, LinkSimple linkSimple, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, linkSimple, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            linkSimple = new LinkSimple(context);
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.moneyfarm.ds.components.LinkSimple");
        LinkSimple linkSimple = (LinkSimple) view;
        linkSimple.setText(component.getTitle());
        LinkSimple.setIcon$default(linkSimple, HugeIcons.INSTANCE.getIcon("download-square-02"), null, 20, 0, 10, null);
        linkSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.DownloadLinkComponent$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DownloadLinkComponent.this.getFile();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getFile() {
        FragmentActivity pageActivity;
        VMComponent mComponent = getMComponent();
        VMDownloadLink vMDownloadLink = mComponent instanceof VMDownloadLink ? (VMDownloadLink) mComponent : null;
        if (vMDownloadLink == null || (pageActivity = getParent().getPageActivity()) == null) {
            return;
        }
        FragmentActivity fragmentActivity = pageActivity;
        if (!PermissionUtils.INSTANCE.canWriteExternalStorage(fragmentActivity)) {
            vMDownloadLink.setWaitingForStoragePermission(true);
            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(pageActivity, getParent().getRequestPermissionLauncher());
            return;
        }
        Object param = vMDownloadLink.getParam("url");
        String str = param instanceof String ? (String) param : null;
        if (str == null) {
            return;
        }
        Object param2 = vMDownloadLink.getParam("fileName");
        String str2 = param2 instanceof String ? (String) param2 : null;
        if (str2 == null) {
            str2 = isNotAttached.toFileName$default(str, null, 1, null);
        }
        CommonUtils.INSTANCE.download(fragmentActivity, linkHandler(str), str2);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onRequestPermissionResult(boolean isGranted) {
        super.onRequestPermissionResult(isGranted);
        VMComponent mComponent = getMComponent();
        VMDownloadLink vMDownloadLink = mComponent instanceof VMDownloadLink ? (VMDownloadLink) mComponent : null;
        if (vMDownloadLink != null && vMDownloadLink.isWaitingForStoragePermission()) {
            vMDownloadLink.setWaitingForStoragePermission(false);
            if (isGranted) {
                getFile();
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.showRationaleForWriteExternalStorage(context);
        }
    }

    private final String linkHandler(String url) {
        try {
            String protocol = new URL(url).getProtocol();
            if (!Intrinsics.areEqual(protocol, ProxyConfig.MATCH_HTTP) && !Intrinsics.areEqual(protocol, "https")) {
                return buildUrlWithHost(url);
            }
            return url;
        } catch (MalformedURLException unused) {
            return buildUrlWithHost(url);
        }
    }

    private final String buildUrlWithHost(String path) {
        try {
            String url = new URL(new URL("https://api.moneyfarm.com/"), path).toString();
            Intrinsics.checkNotNull(url);
            return url;
        } catch (Exception unused) {
            return "https://api.moneyfarm.com/" + path;
        }
    }
}
