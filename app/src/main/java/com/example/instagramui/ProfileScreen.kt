package com.example.instagramui

import android.widget.Space
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ProfileScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopBar(modifier = Modifier)
        },
        content = { contentPadding ->
            MainContent(modifier = Modifier.padding(contentPadding))
        }
    )
}

@Composable
fun MainContent(modifier: Modifier) {
    Column(modifier.fillMaxSize()) {
        ProfileSection()
    }
}


@Composable
fun ProfileSection(modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
        ) {
            ImageBuilder(
                image = painterResource(id = R.drawable.profile_image_instagram_ui),
                modifier = modifier
                    .size(100.dp)
                    .weight(3f)
            )
            FollowStatusBar(modifier = Modifier.weight(7f))
        }

        BioSection(
            name = "Morteza kalaateh / Android developer",
            activityLabel = "Personal",
            description = "کمی معلم، کمی مهندس و بسیار زیاد نمیدانم",
            link = "www.google.com",
            followers = buildAnnotatedString {
                val boldStyle = SpanStyle(
                    fontWeight = FontWeight.Bold
                )
                append("Followed by ")
                pushStyle(boldStyle)
                append("Elon mask")
                pop()
                append(", ")
                pushStyle(boldStyle)
                append("roman ")
                pop()
                append("and ")
                pushStyle(boldStyle)
                append("27 others")
            },
            modifier
        )
        Spacer(modifier.height(10.dp))
        ButtonSection(
            modifier = modifier.fillMaxWidth()
        )
    }
}

@Composable
fun ButtonSection(
    modifier: Modifier
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween,
        modifier = modifier.padding(horizontal = 20.dp)
    ) {
        val minWidth = 100.dp
        val height = 30.dp
        SampleButton(
            modifier = Modifier
                .defaultMinSize(minWidth)
                .height(height),
            text = "Following",
            icon = Icons.Default.KeyboardArrowDown
        )
        SampleButton(
            modifier = Modifier
                .defaultMinSize(minWidth)
                .height(height), text = "Message"
        )
        SampleButton(
            modifier = Modifier
                .defaultMinSize(minWidth)
                .height(height),
            text = "Email",
        )
        SampleButton(
            modifier = Modifier
                .size(height),
            icon = Icons.Default.Person
        )

    }
}

@Composable
fun SampleButton(modifier: Modifier = Modifier, text: String? = null, icon: ImageVector? = null) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .clip(RoundedCornerShape(5.dp))
            .background(Color(0xFFE2E1E1))
            .clickable {}
    ) {
        if (text != null) Text(
            text = text,
            fontWeight = FontWeight.SemiBold,
            overflow = TextOverflow.Ellipsis
        )
        if (icon != null) Icon(imageVector = icon, contentDescription = "", tint = Color.Black)

    }
}

@Composable
fun BioSection(
    name: String,
    activityLabel: String,
    description: String,
    link: String,
    followers: AnnotatedString,
    modifier: Modifier
) {
    val letterSpacing = 0.5.sp
    val lineHeight = 20.sp

    Column(
        modifier
            .fillMaxWidth()
            .padding(20.dp)
    ) {

        Text(
            text = name,
            fontWeight = FontWeight.Bold,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight
        )
        Text(
            text = activityLabel,
            fontWeight = FontWeight.Medium,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight,
            color = Color.Gray
        )
        Text(
            text = description,
            fontWeight = FontWeight.Medium,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight
        )
        Text(
            text = link,
            fontWeight = FontWeight.Medium,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight,
            color = Color.Blue
        )
        Text(
            text = followers,
            fontWeight = FontWeight.Medium,
            fontSize = 13.sp,
            letterSpacing = letterSpacing,
            lineHeight = lineHeight
        )
    }

}

@Composable
fun FollowStatusBar(modifier: Modifier) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceAround,
        modifier = modifier
    ) {
        FollowSection(number = "3", label = "Posts", modifier = modifier)
        FollowSection(number = "49K", label = "Followers", modifier = modifier)
        FollowSection(number = "13", label = "Following", modifier = modifier)

    }
}

@Composable
fun FollowSection(number: String, label: String, modifier: Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
    ) {
        Text(text = number, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = label, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun ImageBuilder(image: Painter, modifier: Modifier) {
    Image(
        painter = image, contentDescription = "",
        modifier = modifier
            .aspectRatio(1f, matchHeightConstraintsFirst = true)
            .border(width = 2.dp, color = Color.LightGray, shape = CircleShape)
            .padding(5.dp)
            .clip(CircleShape)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(modifier: Modifier) {
    TopAppBar(
        title = {
            Text(
                text = "morteza kalaateh", modifier.padding(start = 20.dp, bottom = 6.dp),
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = "back",
                modifier.size(30.dp)
            )
        },
        actions = {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(
                    imageVector = Icons.Outlined.Notifications,
                    contentDescription = "back",
                    modifier.size(30.dp),
                    tint = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.MoreVert,
                    contentDescription = "back",
                    modifier.size(30.dp),
                    tint = Color.Black
                )
            }
        }
    )
}