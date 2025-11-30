package com.moneyfarm.sections.instrument.composable;

import android.content.Context;
import android.widget.ImageView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.ImageLoader;
import coil3.request.Disposable;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.SuccessResult;
import coil3.size.Dimension;
import com.moneyfarm.R;
import com.moneyfarm.ui.CustomLogoImageView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InstrumentLogoWrapper.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0003\u0010\u0012\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/InstrumentLogoWrapper;", "", "imageLoader", "Lcoil3/ImageLoader;", TypedValues.AttributesType.S_TARGET, "Lcom/moneyfarm/ui/CustomLogoImageView;", "<init>", "(Lcoil3/ImageLoader;Lcom/moneyfarm/ui/CustomLogoImageView;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "load", "Lcoil3/request/Disposable;", "url", "", "placeholderRes", "", "iconDimens", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class InstrumentLogoWrapper {
    private final ImageLoader imageLoader;
    private final CustomLogoImageView target;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public /* synthetic */ InstrumentLogoWrapper(ImageLoader imageLoader, CustomLogoImageView customLogoImageView, DefaultConstructorMarker defaultConstructorMarker) {
        this(imageLoader, customLogoImageView);
    }

    private InstrumentLogoWrapper(ImageLoader imageLoader, CustomLogoImageView customLogoImageView) {
        this.imageLoader = imageLoader;
        this.target = customLogoImageView;
    }

    /* compiled from: InstrumentLogoWrapper.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/instrument/composable/InstrumentLogoWrapper$Companion;", "", "<init>", "()V", "into", "Lcom/moneyfarm/sections/instrument/composable/InstrumentLogoWrapper;", TypedValues.AttributesType.S_TARGET, "Lcom/moneyfarm/ui/CustomLogoImageView;", "imageLoader", "Lcoil3/ImageLoader;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InstrumentLogoWrapper into(CustomLogoImageView target, ImageLoader imageLoader) {
            Intrinsics.checkNotNullParameter(target, "target");
            Intrinsics.checkNotNullParameter(imageLoader, "imageLoader");
            return new InstrumentLogoWrapper(imageLoader, target, null);
        }
    }

    private final Context getContext() {
        Context context = this.target.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public static /* synthetic */ Disposable load$default(InstrumentLogoWrapper instrumentLogoWrapper, String str, int i, int i2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = R.dimen.instrument_logo_size;
        }
        return instrumentLogoWrapper.load(str, i, i2);
    }

    public final Disposable load(String url, int placeholderRes, int iconDimens) {
        ImageRequest.Builder builder = new ImageRequest.Builder(getContext());
        this.target.setVisibility(0);
        builder.data(url);
        ImageRequests_androidKt.target(builder, this.target.getLogoView());
        int m9991constructorimpl = Dimension.Pixels.m9991constructorimpl(getContext().getResources().getDimensionPixelSize(iconDimens));
        builder.size(Dimension.Pixels.m9990boximpl(m9991constructorimpl), Dimension.Pixels.m9990boximpl(m9991constructorimpl));
        this.target.setIconDimens(iconDimens);
        ImageRequestsKt.crossfade(builder, true);
        ImageRequests_androidKt.placeholder(builder, placeholderRes);
        ImageRequests_androidKt.error(builder, placeholderRes);
        builder.listener(new ImageRequest.Listener() { // from class: com.moneyfarm.sections.instrument.composable.InstrumentLogoWrapper$load$1$1
            @Override // coil3.request.ImageRequest.Listener
            public void onCancel(ImageRequest imageRequest) {
                super.onCancel(imageRequest);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                super.onError(imageRequest, errorResult);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onStart(ImageRequest imageRequest) {
                super.onStart(imageRequest);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onSuccess(ImageRequest request, SuccessResult result) {
                CustomLogoImageView customLogoImageView;
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(result, "result");
                super.onSuccess(request, result);
                customLogoImageView = InstrumentLogoWrapper.this.target;
                customLogoImageView.getLogoView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            }
        });
        return this.imageLoader.enqueue(builder.build());
    }
}
